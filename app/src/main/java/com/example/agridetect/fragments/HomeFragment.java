package com.example.agridetect.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.agridetect.R;
import com.example.agridetect.activities.MainActivity;
import com.example.agridetect.activities.ResultActivity;
import com.example.agridetect.activities.SettingsActivity;
import com.example.agridetect.adapters.HistoryAdapter;
import com.example.agridetect.database.AppDatabase;
import com.example.agridetect.databinding.FragmentHomeBinding;
import com.example.agridetect.models.ScanHistory;


public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private HistoryAdapter adapter;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentHomeBinding.inflate(inflater,container,false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupRecyclerView();
        observeRecentScans();

        binding.btnQuickScan.setOnClickListener(v -> {
            requireActivity()
                    .findViewById(R.id.bottom_navigation)
                    .performClick();

            ((com.google.android.material.bottomnavigation.BottomNavigationView)
                    requireActivity().findViewById(R.id.bottom_navigation))
                    .setSelectedItemId(R.id.nav_scan);
        });

        binding.ivSettings.setOnClickListener(v->{

            startActivity(new Intent(getContext(),
                    SettingsActivity.class));
        });




    }

    private void setupRecyclerView() {
        adapter = new HistoryAdapter(
                new HistoryAdapter.OnItemClickListener() {
                    @Override
                    public void onItemClick(ScanHistory scan) {
                        Intent intent = new Intent(getContext(),
                                ResultActivity.class);
                        intent.putExtra(
                                ResultActivity.EXTRA_IMAGE_PATH,
                                scan.getImagePath());
                        intent.putExtra(
                                ResultActivity.EXTRA_PLANT_NAME,
                                scan.getPlantName());
                        intent.putExtra(
                                ResultActivity.EXTRA_SCIENTIFIC_NAME,
                                scan.getScientificName());
                        intent.putExtra(
                                ResultActivity.EXTRA_CONFIDENCE,
                                scan.getConfidence());
                        intent.putExtra(
                                ResultActivity.EXTRA_DISEASE_STATUS,
                                scan.getDiseaseStatus());
                        intent.putExtra(
                                ResultActivity.EXTRA_TREATMENT,
                                scan.getTreatment());
                        intent.putExtra(
                                ResultActivity.EXTRA_FAMILY,
                                scan.getFamily());
                        startActivity(intent);
                    }

                    @Override
                    public void onItemLongClick(ScanHistory scan) {
                        // Home mein delete nahi karenge
                    }
                });

        binding.rvRecentScans.setLayoutManager(
                new LinearLayoutManager(getContext()));
        binding.rvRecentScans.setAdapter(adapter);
    }


    private void observeRecentScans() {
        AppDatabase.getInstance(requireContext())
                .scanHistoryDao()
                .getRecentScans()
                .observe(getViewLifecycleOwner(), scans -> {
                    if (scans == null || scans.isEmpty()) {
                        binding.tvNoScans.setVisibility(View.VISIBLE);
                        binding.rvRecentScans.setVisibility(View.GONE);
                    } else {
                        binding.tvNoScans.setVisibility(View.GONE);
                        binding.rvRecentScans.setVisibility(View.VISIBLE);
                        adapter.setList(scans);
                    }
                });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}