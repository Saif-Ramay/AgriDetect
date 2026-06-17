package com.example.agridetect.api;

import com.example.agridetect.models.PlantNetDiseaseResponse;
import com.example.agridetect.models.PlantNetResponse;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface PlantNetApiService {

    // ── Plant Identification ──────────────────────────────────────────────────
    @Multipart
    @POST("v2/identify/{project}")
    Call<PlantNetResponse> identifyPlant(
            @Path("project") String project,
            @Query("api-key") String apiKey,
            @Query("include-related-images") boolean includeRelatedImages,
            @Part("organs") RequestBody organs,
            @Part MultipartBody.Part image
    );

    // ── Disease Detection ─────────────────────────────────────────────────────
    @Multipart
    @POST("v2/diseases/identify")
    Call<PlantNetDiseaseResponse> identifyDisease(
            @Query("api-key") String apiKey,
            @Query("include-related-images") boolean includeRelatedImages,
            @Query("nb-results") int nbResults,
            @Part MultipartBody.Part image
    );
}