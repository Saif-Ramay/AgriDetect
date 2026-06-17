package com.example.agridetect.activities;

import android.graphics.BitmapFactory;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.agridetect.databinding.ActivityResultBinding;
import com.example.agridetect.R;
import com.example.agridetect.database.AppDatabase;
import com.example.agridetect.models.ScanHistory;
import java.util.concurrent.Executors;

public class ResultActivity extends AppCompatActivity {

    public static final String EXTRA_IMAGE_PATH = "image_path";
    public static final String EXTRA_PLANT_NAME = "plant_name";
    public static final String EXTRA_SCIENTIFIC_NAME = "scientific_name";
    public static final String EXTRA_CONFIDENCE = "confidence";
    public static final String EXTRA_DISEASE_STATUS = "disease_status";
    public static final String EXTRA_TREATMENT = "treatment";
    public static final String EXTRA_FAMILY = "family";

    private ActivityResultBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityResultBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Intent se data lo
        String imagePath    = getIntent().getStringExtra(EXTRA_IMAGE_PATH);
        String plantName    = getIntent().getStringExtra(EXTRA_PLANT_NAME);
        String sciName      = getIntent().getStringExtra(EXTRA_SCIENTIFIC_NAME);
        int    confidence   = getIntent().getIntExtra(EXTRA_CONFIDENCE, 0);
        String disease      = getIntent().getStringExtra(EXTRA_DISEASE_STATUS);
        String treatment    = getIntent().getStringExtra(EXTRA_TREATMENT);
        String family       = getIntent().getStringExtra(EXTRA_FAMILY);

        // UI mein data dikhao
        displayData(imagePath, plantName, sciName,
                confidence, disease, treatment, family);

        // Back button
        binding.ivBack.setOnClickListener(v -> finish());

        // Scan Again button
        binding.btnScanAgain.setOnClickListener(v -> finish());

        boolean fromScan = getIntent().getBooleanExtra("from_scan", false);
// Sirf tab save karo jab scan se aaya ho
        if (fromScan) {
            saveToHistory(imagePath, plantName, sciName,
                    confidence, disease, treatment, family);
        }


    }

    private void displayData(String imagePath, String plantName,
                             String sciName, int confidence,
                             String disease, String treatment,
                             String family) {

        // Plant image dikhao
        if (imagePath != null) {
            binding.ivPlant.setImageBitmap(
                    BitmapFactory.decodeFile(imagePath));
        }

        // Plant name
        binding.tvPlantName.setText(
                plantName != null ? plantName : "Unknown Plant");

        // Scientific name
        binding.tvScientificName.setText(
                sciName != null ? sciName : "");

        // Family
        binding.tvFamily.setText(
                family != null ? "Family: " + family : "");

        // Confidence
        binding.tvConfidence.setText(confidence + "%");
        binding.progressConfidence.setProgress(confidence);

        // Disease status
        if (disease != null) {
            binding.tvDiseaseStatus.setText(disease);

            // Healthy = green, Diseased = red
            if (disease.equals("No Disease Detected")) {
                binding.tvDiseaseStatus.setTextColor(
                        getColor(R.color.status_healthy));
            } else {
                binding.tvDiseaseStatus.setTextColor(
                        getColor(R.color.status_diseased));
            }
        }

        // Treatment tips
        binding.tvTreatment.setText(
                treatment != null ? treatment : "");


    }
    private void saveToHistory(String imagePath, String plantName,
                               String sciName, int confidence,
                               String disease, String treatment,
                               String family) {

        ScanHistory scan = new ScanHistory(
                imagePath, plantName, sciName,
                confidence, disease, treatment, family);

        Executors.newSingleThreadExecutor().execute(() ->
                AppDatabase.getInstance(this)
                        .scanHistoryDao()
                        .insert(scan));
    }

}