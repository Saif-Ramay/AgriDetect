package com.example.agridetect.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.example.agridetect.R;
import com.example.agridetect.adapters.OnboardingAdapter;
import com.example.agridetect.databinding.ActivityOnboardingBinding;
import com.example.agridetect.models.OnboardingModel;

import java.util.ArrayList;
import java.util.List;

public class activity_onboarding extends AppCompatActivity {

    private ActivityOnboardingBinding binding;
    private int currentPage = 0;
    private static final int TOTAL_PAGES = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOnboardingBinding.inflate(
                getLayoutInflater());
        setContentView(binding.getRoot());

        setupViewPager();
        setupDots();
        setupButtons();
    }

    private void setupViewPager() {
        List<OnboardingModel> items = new ArrayList<>();

        items.add(new OnboardingModel(
                "Detect Plant Diseases",
                "Take a photo of your plant leaf and our AI will instantly identify any diseases affecting your crops.",
                android.R.drawable.ic_menu_camera));

        items.add(new OnboardingModel(
                "AI-Powered Diagnosis",
                "Our advanced AI analyzes your plant images with high accuracy to provide fast and reliable disease detection.",
                android.R.drawable.ic_menu_search));

        items.add(new OnboardingModel(
                "Treatment & Prevention",
                "Get detailed treatment suggestions and prevention tips to keep your plants healthy and your harvest safe.",
                android.R.drawable.ic_menu_info_details));

        OnboardingAdapter adapter = new OnboardingAdapter(items);
        binding.viewPager.setAdapter(adapter);

        // Page change listener
        binding.viewPager.registerOnPageChangeCallback(
                new ViewPager2.OnPageChangeCallback() {
                    @Override
                    public void onPageSelected(int position) {
                        currentPage = position;
                        updateButton();
                    }
                });
    }

    private void setupDots() {
        binding.dotsIndicator.attachTo(binding.viewPager);
    }

    private void setupButtons() {
        // Next button
        binding.btnNext.setOnClickListener(v -> {
            if (currentPage < TOTAL_PAGES - 1) {
                binding.viewPager.setCurrentItem(
                        currentPage + 1, true);
            } else {
                goToMain();
            }
        });

        // Skip button
        binding.tvSkip.setOnClickListener(v -> goToMain());
    }

    private void updateButton() {
        if (currentPage == TOTAL_PAGES - 1) {
            binding.btnNext.setText("Get Started 🌿");
        } else {
            binding.btnNext.setText("Next");
        }
    }

    private void goToMain() {
        SharedPreferences.Editor editor = getSharedPreferences(
                "agridetect_prefs", MODE_PRIVATE).edit();
        editor.putBoolean("is_first_time", false);
        editor.apply();

        Intent intent = new Intent(this, MainActivity.class);
        // Back stack clear karo — wapas onboarding na aaye
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}