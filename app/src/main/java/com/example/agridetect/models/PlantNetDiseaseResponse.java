package com.example.agridetect.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class PlantNetDiseaseResponse {

    @SerializedName("results")
    private List<DiseaseResult> results;

    @SerializedName("remainingIdentificationRequests")
    private int remainingRequests;

    public List<DiseaseResult> getResults() { return results; }
    public int getRemainingRequests() { return remainingRequests; }

    // ── Disease Result ────────────────────────────────────────────────────────
    public static class DiseaseResult {

        @SerializedName("name")
        private String name;          // EPPO code e.g. "APHISP"

        @SerializedName("score")
        private double score;         // Confidence 0-1

        @SerializedName("description")
        private String description;   // Disease name

        public String getName() { return name; }
        public double getScore() { return score; }
        public String getDescription() { return description; }

        // Confidence 0-100 mein
        public int getConfidencePercent() {
            return (int) Math.round(score * 100);
        }

        // Healthy hai ya nahi
        public boolean isHealthy() {
            return name != null &&
                    name.equalsIgnoreCase("PLANTNET_HEALTHY");
        }
    }
}