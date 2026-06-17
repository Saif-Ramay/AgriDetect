package com.example.agridetect.activities;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.agridetect.fragments.HistoryFragment;
import com.example.agridetect.fragments.HomeFragment;
import com.example.agridetect.R;
import com.example.agridetect.fragments.ScanFragment;
import com.example.agridetect.databinding.ActivityMainBinding;

import androidx.appcompat.app.AppCompatDelegate;
import android.content.SharedPreferences;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);



            binding = ActivityMainBinding.inflate(getLayoutInflater());
            setContentView(binding.getRoot());


        loadFragment(new HomeFragment());


    binding.bottomNavigation.setOnItemSelectedListener(item->{

        int id = item.getItemId();

        if (id == R.id.nav_home) {
            loadFragment(new HomeFragment());
            return true;
        } else if (id == R.id.nav_scan) {
            loadFragment(new ScanFragment());
            return true;
        } else if (id == R.id.nav_history) {
            loadFragment(new HistoryFragment());
            return true;
        }

        return false;
    });

        // Back press handle karna
        getOnBackPressedDispatcher().addCallback(this,
                new androidx.activity.OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {
                        Fragment current = getSupportFragmentManager()
                                .findFragmentById(R.id.fragment_container);

                        if (current instanceof HomeFragment) {
                            finish(); // App band karo
                        } else {
                            binding.bottomNavigation
                                    .setSelectedItemId(R.id.nav_home);
                        }
                    }
                });

    }

    public void loadFragment(Fragment fragment){
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }


}
