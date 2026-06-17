package com.example.agridetect.models;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "scan_history")
public class ScanHistory {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo(name = "image_path")
    private String imagePath;

    @ColumnInfo(name = "plant_name")
    private String plantName;

    @ColumnInfo(name = "scientific_name")
    private String scientificName;

    @ColumnInfo(name = "confidence")
    private int confidence;

    @ColumnInfo(name = "disease_status")
    private String diseaseStatus;

    @ColumnInfo(name = "treatment")
    private String treatment;

    @ColumnInfo(name = "family")
    private String family;

    @ColumnInfo(name = "scan_date")
    private long scanDate;

    // Constructor
    public ScanHistory(String imagePath, String plantName,
                       String scientificName, int confidence,
                       String diseaseStatus, String treatment,
                       String family) {
        this.imagePath      = imagePath;
        this.plantName      = plantName;
        this.scientificName = scientificName;
        this.confidence     = confidence;
        this.diseaseStatus  = diseaseStatus;
        this.treatment      = treatment;
        this.family         = family;
        this.scanDate       = System.currentTimeMillis();
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public String getPlantName() { return plantName; }
    public void setPlantName(String plantName) { this.plantName = plantName; }

    public String getScientificName() { return scientificName; }
    public void setScientificName(String scientificName) { this.scientificName = scientificName; }

    public int getConfidence() { return confidence; }
    public void setConfidence(int confidence) { this.confidence = confidence; }

    public String getDiseaseStatus() { return diseaseStatus; }
    public void setDiseaseStatus(String diseaseStatus) { this.diseaseStatus = diseaseStatus; }

    public String getTreatment() { return treatment; }
    public void setTreatment(String treatment) { this.treatment = treatment; }

    public String getFamily() { return family; }
    public void setFamily(String family) { this.family = family; }

    public long getScanDate() { return scanDate; }
    public void setScanDate(long scanDate) { this.scanDate = scanDate; }
}