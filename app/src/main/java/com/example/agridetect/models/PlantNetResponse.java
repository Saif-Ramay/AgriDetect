package com.example.agridetect.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class PlantNetResponse {

    @SerializedName("results")
    private List<Result> results;

    public List<Result> getResults() { return results; }

    // ── Result ────────────────────────────────────────────────────────────────
    public static class Result {

        @SerializedName("score")
        private double score;

        @SerializedName("species")
        private Species species;

        public double getScore() { return score; }
        public Species getSpecies() { return species; }

        // Confidence 0-100 mein
        public int getConfidencePercent() {
            return (int) Math.round(score * 100);
        }
    }

    // ── Species ───────────────────────────────────────────────────────────────
    public static class Species {

        @SerializedName("scientificNameWithoutAuthor")
        private String scientificName;

        @SerializedName("commonNames")
        private List<String> commonNames;

        @SerializedName("family")
        private Family family;

        public String getScientificName() { return scientificName; }
        public List<String> getCommonNames() { return commonNames; }
        public Family getFamily() { return family; }

        // Pehla common name lo
        public String getPrimaryCommonName() {
            if (commonNames != null && !commonNames.isEmpty()) {
                return commonNames.get(0);
            }
            return scientificName;
        }
    }

    // ── Family ────────────────────────────────────────────────────────────────
    public static class Family {

        @SerializedName("scientificNameWithoutAuthor")
        private String scientificName;

        public String getScientificName() { return scientificName; }
    }
}