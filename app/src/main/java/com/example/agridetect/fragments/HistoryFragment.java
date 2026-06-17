package com.example.agridetect.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.agridetect.activities.ResultActivity;
import com.example.agridetect.adapters.HistoryAdapter;
import com.example.agridetect.database.AppDatabase;
import com.example.agridetect.databinding.FragmentHistoryBinding;
import com.example.agridetect.models.ScanHistory;

import java.util.concurrent.Executors;

public class HistoryFragment extends Fragment {

    private FragmentHistoryBinding binding;
    private HistoryAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentHistoryBinding.inflate(
                inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupRecyclerView();
        observeHistory();

        binding.tvClearAll.setOnClickListener(
                v -> showClearDialog());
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
                        new AlertDialog.Builder(requireContext())
                                .setTitle("Delete Scan")
                                .setMessage(
                                        "Delete this scan record?")
                                .setPositiveButton("Delete",
                                        (d, w) -> deleteScan(scan))
                                .setNegativeButton("Cancel", null)
                                .show();
                    }
                });

        binding.rvHistory.setLayoutManager(
                new LinearLayoutManager(getContext()));
        binding.rvHistory.setAdapter(adapter);
    }

    private void observeHistory() {
        AppDatabase.getInstance(requireContext())
                .scanHistoryDao()
                .getAllScans()
                .observe(getViewLifecycleOwner(), scans -> {
                    if (scans == null || scans.isEmpty()) {
                        binding.llEmpty.setVisibility(View.VISIBLE);
                        binding.rvHistory.setVisibility(View.GONE);
                    } else {
                        binding.llEmpty.setVisibility(View.GONE);
                        binding.rvHistory.setVisibility(View.VISIBLE);
                        adapter.setList(scans);
                    }
                });
    }

    private void deleteScan(ScanHistory scan) {
        Executors.newSingleThreadExecutor().execute(() ->
                AppDatabase.getInstance(requireContext())
                        .scanHistoryDao()
                        .delete(scan));
    }

    private void showClearDialog() {
        new AlertDialog.Builder(requireContext())
                .setTitle("Clear History")
                .setMessage(
                        "Delete all records? Cannot be undone.")
                .setPositiveButton("Delete All", (d, w) ->
                        Executors.newSingleThreadExecutor()
                                .execute(() ->
                                        AppDatabase.getInstance(
                                                        requireContext())
                                                .scanHistoryDao()
                                                .deleteAll()))
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}