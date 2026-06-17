package com.example.agridetect.utils;

import java.util.HashMap;
import java.util.Map;

public class TreatmentAdvisor {

    private static final Map<String, String> TIPS_MAP = new HashMap<>();

    static {

        // ── Aphids / Insects ──────────────────────────────────────────────────
        TIPS_MAP.put("aphis",
                "🛡️ Prevention:\n" +
                        "• Inspect plants regularly for aphid colonies\n" +
                        "• Use reflective mulches to repel aphids\n\n" +
                        "🌿 Biological:\n" +
                        "• Introduce ladybugs or lacewings\n" +
                        "• Spray neem oil solution weekly\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply imidacloprid or pyrethrin insecticide\n" +
                        "• Use insecticidal soap spray");

        // ── Powdery Mildew ────────────────────────────────────────────────────
        TIPS_MAP.put("powdery mildew",
                "🛡️ Prevention:\n" +
                        "• Avoid overhead irrigation\n" +
                        "• Ensure good air circulation\n\n" +
                        "🌿 Biological:\n" +
                        "• Spray diluted milk solution (40% milk)\n" +
                        "• Apply potassium bicarbonate\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply sulfur-based fungicide\n" +
                        "• Use myclobutanil or tebuconazole");

        // ── Downy Mildew ──────────────────────────────────────────────────────
        TIPS_MAP.put("downy mildew",
                "🛡️ Prevention:\n" +
                        "• Water at base, avoid wetting leaves\n" +
                        "• Remove infected plant debris\n\n" +
                        "🌿 Biological:\n" +
                        "• Apply Bacillus subtilis spray\n" +
                        "• Use copper-based organic fungicide\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply metalaxyl or mancozeb\n" +
                        "• Use chlorothalonil fungicide");

        // ── Blight ───────────────────────────────────────────────────────────
        TIPS_MAP.put("blight",
                "🛡️ Prevention:\n" +
                        "• Rotate crops every season\n" +
                        "• Remove and destroy infected plants\n\n" +
                        "🌿 Biological:\n" +
                        "• Apply Trichoderma-based biocontrol\n" +
                        "• Use copper oxychloride spray\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply mancozeb or chlorothalonil\n" +
                        "• Use azoxystrobin fungicide");

        // ── Rust ─────────────────────────────────────────────────────────────
        TIPS_MAP.put("rust",
                "🛡️ Prevention:\n" +
                        "• Plant resistant varieties\n" +
                        "• Remove infected leaves immediately\n\n" +
                        "🌿 Biological:\n" +
                        "• Apply neem oil spray\n" +
                        "• Use sulfur dust on leaves\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply triazole fungicide\n" +
                        "• Use propiconazole or tebuconazole");

        // ── Anthracnose ───────────────────────────────────────────────────────
        TIPS_MAP.put("anthracnose",
                "🛡️ Prevention:\n" +
                        "• Avoid overhead watering\n" +
                        "• Prune for better air circulation\n\n" +
                        "🌿 Biological:\n" +
                        "• Apply copper-based spray\n" +
                        "• Use Bacillus subtilis\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply azoxystrobin or chlorothalonil\n" +
                        "• Use mancozeb fungicide");

        // ── Leaf Spot ─────────────────────────────────────────────────────────
        TIPS_MAP.put("leaf spot",
                "🛡️ Prevention:\n" +
                        "• Remove infected leaves immediately\n" +
                        "• Avoid wetting foliage\n\n" +
                        "🌿 Biological:\n" +
                        "• Spray neem oil solution\n" +
                        "• Apply copper fungicide\n\n" +
                        "💊 Chemical:\n" +
                        "• Use mancozeb or iprodione\n" +
                        "• Apply chlorothalonil spray");

        // ── Canker ───────────────────────────────────────────────────────────
        TIPS_MAP.put("canker",
                "🛡️ Prevention:\n" +
                        "• Prune infected branches 30cm below lesion\n" +
                        "• Disinfect tools with bleach\n\n" +
                        "🌿 Biological:\n" +
                        "• Apply copper-based spray after pruning\n" +
                        "• Use Trichoderma biocontrol\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply copper hydroxide\n" +
                        "• Use thiophanate-methyl fungicide");

        // ── Mosaic Virus ──────────────────────────────────────────────────────
        TIPS_MAP.put("mosaic",
                "🛡️ Prevention:\n" +
                        "• Remove and destroy infected plants\n" +
                        "• Control aphid vectors with insecticide\n\n" +
                        "🌿 Biological:\n" +
                        "• Use reflective mulch to repel aphids\n" +
                        "• Introduce beneficial insects\n\n" +
                        "💊 Chemical:\n" +
                        "• No cure — remove infected plants\n" +
                        "• Control insect vectors with pyrethrin");

        // ── Root Rot ──────────────────────────────────────────────────────────
        TIPS_MAP.put("root rot",
                "🛡️ Prevention:\n" +
                        "• Ensure proper soil drainage\n" +
                        "• Avoid overwatering\n\n" +
                        "🌿 Biological:\n" +
                        "• Apply Trichoderma to soil\n" +
                        "• Use Bacillus subtilis soil drench\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply metalaxyl soil drench\n" +
                        "• Use fosetyl-aluminum fungicide");

        // ── Bacterial Spot ────────────────────────────────────────────────────
        TIPS_MAP.put("bacterial",
                "🛡️ Prevention:\n" +
                        "• Use certified disease-free seeds\n" +
                        "• Avoid working with wet plants\n\n" +
                        "🌿 Biological:\n" +
                        "• Apply copper-based bactericide\n" +
                        "• Use Bacillus subtilis spray\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply copper hydroxide spray\n" +
                        "• Use streptomycin bactericide");

        // ── Whitefly ─────────────────────────────────────────────────────────
        TIPS_MAP.put("whitefly",
                "🛡️ Prevention:\n" +
                        "• Use yellow sticky traps\n" +
                        "• Inspect undersides of leaves regularly\n\n" +
                        "🌿 Biological:\n" +
                        "• Introduce Encarsia parasitic wasps\n" +
                        "• Spray insecticidal soap\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply imidacloprid insecticide\n" +
                        "• Use pyrethrin spray");

        // ── Spider Mite ───────────────────────────────────────────────────────
        TIPS_MAP.put("mite",
                "🛡️ Prevention:\n" +
                        "• Keep plants well-watered\n" +
                        "• Avoid dusty conditions\n\n" +
                        "🌿 Biological:\n" +
                        "• Introduce predatory mites\n" +
                        "• Spray neem oil solution\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply abamectin miticide\n" +
                        "• Use bifenazate spray");

        // ── Fusarium ─────────────────────────────────────────────────────────
        TIPS_MAP.put("fusarium",
                "🛡️ Prevention:\n" +
                        "• Rotate crops every 3-4 years\n" +
                        "• Use resistant varieties\n\n" +
                        "🌿 Biological:\n" +
                        "• Apply Trichoderma to soil\n" +
                        "• Use Bacillus subtilis drench\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply thiophanate-methyl\n" +
                        "• Use fludioxonil seed treatment");

        // ── Scab ─────────────────────────────────────────────────────────────
        TIPS_MAP.put("scab",
                "🛡️ Prevention:\n" +
                        "• Remove fallen leaves and fruit\n" +
                        "• Plant resistant varieties\n\n" +
                        "🌿 Biological:\n" +
                        "• Apply copper-based spray\n" +
                        "• Use sulfur fungicide\n\n" +
                        "💊 Chemical:\n" +
                        "• Apply myclobutanil or captan\n" +
                        "• Use difenoconazole fungicide");

        // ── Healthy ───────────────────────────────────────────────────────────
        TIPS_MAP.put("healthy",
                "✅ Your plant looks healthy!\n\n" +
                        "🌿 Keep it healthy:\n" +
                        "• Water regularly at the base\n" +
                        "• Ensure proper sunlight\n" +
                        "• Use balanced fertilizer\n" +
                        "• Inspect leaves weekly\n" +
                        "• Maintain good air circulation");
    }

    /**
     * Disease description se treatment tips lo
     * Partial match use karta hai
     */
    public static String getTreatmentTips(String diseaseDescription) {
        if (diseaseDescription == null || diseaseDescription.isEmpty()) {
            return getDefaultTips();
        }

        String lower = diseaseDescription.toLowerCase();

        // Healthy check
        if (lower.contains("healthy")) {
            return TIPS_MAP.get("healthy");
        }

        // Partial match dhundo
        for (Map.Entry<String, String> entry : TIPS_MAP.entrySet()) {
            if (lower.contains(entry.getKey())) {
                return entry.getValue();
            }
        }

        return getDefaultTips();
    }

    /**
     * Default tips jab koi match na ho
     */
    private static String getDefaultTips() {
        return "🛡️ General Prevention:\n" +
                "• Remove and destroy infected plant parts\n" +
                "• Avoid overhead irrigation\n" +
                "• Ensure good air circulation\n\n" +
                "🌿 Biological Control:\n" +
                "• Apply neem oil spray weekly\n" +
                "• Use copper-based organic fungicide\n\n" +
                "💊 Chemical Control:\n" +
                "• Consult local agricultural expert\n" +
                "• Visit nearest agricultural office\n" +
                "• Use recommended fungicide/pesticide";
    }

    /**
     * getDiseaseStatus — PlantNet identify ke liye fallback
     */
    public static String getDiseaseStatus(String scientificName) {
        if (scientificName == null) return "Unknown";
        return "No Disease Detected";
    }
}