package com.example.agridetect.activities;

import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.agridetect.databinding.ActivitySettingsBinding;

public class SettingsActivity extends AppCompatActivity {

    private ActivitySettingsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.ivBack.setOnClickListener(v -> finish());

        binding.llPrivacyPolicy.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Privacy Policy")
                        .setMessage("AgriDetect collects plant images only for disease detection. Your data is never shared with third parties.")
                        .setPositiveButton("OK", null)
                        .show());

        binding.llAbout.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("AgriDetect")
                        .setMessage("Version 1.0\n\nAI-powered plant disease detection app.\n\nHelping farmers detect and treat plant diseases quickly.")
                        .setPositiveButton("OK", null)
                        .show());
    }
}