package com.example.agridetect.fragments;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.agridetect.BuildConfig;
import com.example.agridetect.activities.ResultActivity;
import com.example.agridetect.api.ApiClient;
import com.example.agridetect.api.PlantNetApiService;
import com.example.agridetect.databinding.FragmentScanBinding;
import com.example.agridetect.models.PlantNetResponse;
import com.example.agridetect.utils.ImageUtils;
import com.example.agridetect.utils.TreatmentAdvisor;
import com.google.common.util.concurrent.ListenableFuture;
import com.example.agridetect.models.PlantNetDiseaseResponse;

import java.io.File;
import java.util.concurrent.ExecutionException;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class ScanFragment extends Fragment {


    private FragmentScanBinding binding;
    private ImageCapture imageCapture;

    // Gallery picker
    private final ActivityResultLauncher<String> galleryLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.GetContent(),
                    uri->{
                        if(uri != null){
                            handleImageUri(uri);
                        }
                    });

    // camera permission
    private final ActivityResultLauncher<String> permissionLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.RequestPermission(),
                    granted->{
                        if(granted){
                            startCamera();
                        }
                        else {
                            Toast.makeText(getContext(),"Camera permission required ",Toast.LENGTH_SHORT).show();
                        }
                    });

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentScanBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // camera permission check
        checkCameraPermission();

        binding.btnCapture.setOnClickListener(v->capturePhoto());

        binding.btnGallery.setOnClickListener(v-> galleryLauncher.launch("image/*"));

    }

    private void  checkCameraPermission(){
        if (ContextCompat.checkSelfPermission(
                requireContext(), Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED){
            startCamera();
        }
        else {
            permissionLauncher.launch(Manifest.permission.CAMERA);
        }
    }

    private void startCamera(){

        ListenableFuture<ProcessCameraProvider> cameraProviderFuture =
                ProcessCameraProvider.getInstance(requireContext());

        cameraProviderFuture.addListener(()-> {

            try {
                ProcessCameraProvider cameraProvider = cameraProviderFuture.get();

                //preview
                Preview preview = new Preview.Builder().build();
                preview.setSurfaceProvider(binding.cameraPreview.getSurfaceProvider());

                //image capture
                imageCapture = new ImageCapture.Builder()
                        .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY).build();

                // back camera use
                CameraSelector cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA;

                cameraProvider.unbindAll();
                cameraProvider.bindToLifecycle(
                        getViewLifecycleOwner(),
                        cameraSelector,
                        preview,
                        imageCapture);
            } catch (ExecutionException | InterruptedException e) {
                e.printStackTrace();
            }
        },ContextCompat.getMainExecutor(requireContext()));
    }

    private void capturePhoto(){

        if (imageCapture == null) return;

        try {
            File photoFile = ImageUtils.createImageFile(requireContext());
            ImageCapture.OutputFileOptions options =
                    new ImageCapture.OutputFileOptions.Builder(photoFile).build();

            imageCapture.takePicture(
                    options,
                    ContextCompat.getMainExecutor(requireContext()),
                    new ImageCapture.OnImageSavedCallback() {
                        @Override
                        public void onImageSaved(
                                @NonNull ImageCapture.OutputFileResults output) {
                            // Photo saved — API call karo
                            showLoading(true);
                            callPlantNetApi(photoFile);
                        }
                        @Override
                        public void onError(
                                @NonNull ImageCaptureException exception) {
                            Toast.makeText(getContext(),
                                    "Capture failed. Try again.",
                                    Toast.LENGTH_SHORT).show();
                        }
                    });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ── Handle Gallery Image ──────────────────────────────────────────────────
    private void handleImageUri(Uri uri) {
        showLoading(true);
        new Thread(() -> {
            File file = ImageUtils.getFileFromUri(requireContext(), uri);
            if (file != null) {
                requireActivity().runOnUiThread(() ->
                        callPlantNetApi(file));
            } else {
                requireActivity().runOnUiThread(() -> {
                    showLoading(false);
                    Toast.makeText(getContext(),
                            "Could not load image.",
                            Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    // ── PlantNet API Call ─────────────────────────────────────────────────────
    private void callPlantNetApi(File imageFile) {
        String apiKey = BuildConfig.PLANTNET_API_KEY;

        RequestBody organBody = RequestBody.create(
                "auto", MediaType.parse("text/plain"));

        RequestBody imageBody = RequestBody.create(
                imageFile, MediaType.parse("image/*"));

        MultipartBody.Part imagePart = MultipartBody.Part
                .createFormData("images", imageFile.getName(), imageBody);

        // Step 1: Plant identify karo
        ApiClient.getInstance()
                .getApiService()
                .identifyPlant("all", apiKey, false, organBody, imagePart)
                .enqueue(new Callback<PlantNetResponse>() {

                    @Override
                    public void onResponse(
                            @NonNull Call<PlantNetResponse> call,
                            @NonNull Response<PlantNetResponse> response) {

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().getResults() != null
                                && !response.body().getResults().isEmpty()) {

                            PlantNetResponse.Result top =
                                    response.body().getResults().get(0);

                            // Confidence check karo
                            // 10% se kam matlab plant nahi hai
                            if (top.getConfidencePercent() < 10) {
                                showLoading(false);
                                Toast.makeText(getContext(),
                                        "⚠️ No plant detected! Please take a clear photo of a plant leaf.",
                                        Toast.LENGTH_LONG).show();
                                return;
                            }

                            String plantName = top.getSpecies()
                                    .getPrimaryCommonName();
                            String sciName = top.getSpecies()
                                    .getScientificName();
                            int confidence = top.getConfidencePercent();
                            String family = top.getSpecies()
                                    .getFamily() != null
                                    ? top.getSpecies().getFamily()
                                    .getScientificName() : "Unknown";

                            // Disease detect karo
                            callDiseaseApi(imageFile, plantName,
                                    sciName, confidence, family);

                        } else {
                            showLoading(false);
                            // API na plant detect kar paya
                            Toast.makeText(getContext(),
                                    "🌿 Not a plant! Please capture a plant leaf image.",
                                    Toast.LENGTH_LONG).show();
                        }
                    }

                    @Override
                    public void onFailure(
                            @NonNull Call<PlantNetResponse> call,
                            @NonNull Throwable t) {
                        showLoading(false);
                        Toast.makeText(getContext(),
                                "Network error. Check internet!",
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // ── Disease API Call ──────────────────────────────────────────────────────────
    private void callDiseaseApi(File imageFile, String plantName,
                                String sciName, int confidence,
                                String family) {

        String apiKey = BuildConfig.PLANTNET_API_KEY;

        RequestBody imageBody = RequestBody.create(
                imageFile, MediaType.parse("image/*"));

        MultipartBody.Part imagePart = MultipartBody.Part
                .createFormData("images", imageFile.getName(), imageBody);

        ApiClient.getInstance()
                .getApiService()
                .identifyDisease(apiKey, false, 5, imagePart)
                .enqueue(new Callback<PlantNetDiseaseResponse>() {

                    @Override
                    public void onResponse(
                            @NonNull Call<PlantNetDiseaseResponse> call,
                            @NonNull Response<PlantNetDiseaseResponse> response) {

                        showLoading(false);

                        String disease;
                        String treatment;

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().getResults() != null
                                && !response.body().getResults().isEmpty()) {

                            PlantNetDiseaseResponse.DiseaseResult top =
                                    response.body().getResults().get(0);

                            // Top disease
                            disease = top.getDescription()
                                    + " (" + top.getConfidencePercent()
                                    + "%)";

                            // Treatment tips
                            treatment = TreatmentAdvisor
                                    .getTreatmentTips(
                                            top.getDescription());

                        } else {
                            // Disease API fail — fallback
                            disease = TreatmentAdvisor
                                    .getDiseaseStatus(sciName);
                            treatment = TreatmentAdvisor
                                    .getTreatmentTips(disease);
                        }

                        // Result screen kholo
                        goToResult(imageFile, plantName, sciName,
                                confidence, disease, treatment, family);
                    }

                    @Override
                    public void onFailure(
                            @NonNull Call<PlantNetDiseaseResponse> call,
                            @NonNull Throwable t) {
                        showLoading(false);
                        // Fallback
                        String disease = TreatmentAdvisor
                                .getDiseaseStatus(sciName);
                        String treatment = TreatmentAdvisor
                                .getTreatmentTips(disease);
                        goToResult(imageFile, plantName, sciName,
                                confidence, disease, treatment, family);
                    }
                });
    }

    // ── Result Activity Open karo ─────────────────────────────────────────────────
    private void goToResult(File imageFile, String plantName,
                            String sciName, int confidence,
                            String disease, String treatment,
                            String family) {
        Intent intent = new Intent(getContext(),
                ResultActivity.class);
        intent.putExtra(ResultActivity.EXTRA_IMAGE_PATH,
                imageFile.getAbsolutePath());
        intent.putExtra(ResultActivity.EXTRA_PLANT_NAME,
                plantName);
        intent.putExtra(ResultActivity.EXTRA_SCIENTIFIC_NAME,
                sciName);
        intent.putExtra(ResultActivity.EXTRA_CONFIDENCE,
                confidence);
        intent.putExtra(ResultActivity.EXTRA_DISEASE_STATUS,
                disease);
        intent.putExtra(ResultActivity.EXTRA_TREATMENT,
                treatment);
        intent.putExtra(ResultActivity.EXTRA_FAMILY, family);
        intent.putExtra("from_scan", true);
        startActivity(intent);
    }

    // ── Loading ───────────────────────────────────────────────────────────────
    private void showLoading(boolean show) {
        // Baad mein loading animation add karenge
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}