package com.example.agridetect.models;

public class OnboardingModel {

    private String title;
    private String description;
    private int imageRes;

    public OnboardingModel(String title,
                           String description,
                           int imageRes) {
        this.title       = title;
        this.description = description;
        this.imageRes    = imageRes;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getImageRes() { return imageRes; }
}