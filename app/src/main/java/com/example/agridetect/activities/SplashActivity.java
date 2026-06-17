package com.example.agridetect.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

import com.example.agridetect.databinding.ActivitySplashBinding;
import androidx.appcompat.app.AppCompatDelegate;
import android.content.SharedPreferences;

public class SplashActivity extends AppCompatActivity {

    private ActivitySplashBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        binding = ActivitySplashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 2.5 second baad OnBoarding ya MainActivity par jao
        new Handler(Looper.getMainLooper()).postDelayed(() -> {

            // Pehli baar open ho toh Onboarding
            // Dobara open ho toh MainActivity
            boolean isFirstTime = getSharedPreferences(
                    "agridetect_prefs", MODE_PRIVATE)
                    .getBoolean("is_first_time", true);

            if (isFirstTime) {
                startActivity(new Intent(this,
                        activity_onboarding.class));
            } else {
                startActivity(new Intent(this,
                        MainActivity.class));
            }
            finish();

        }, 2500);
    }
}