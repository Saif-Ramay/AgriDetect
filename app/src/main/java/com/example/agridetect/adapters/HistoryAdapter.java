package com.example.agridetect.adapters;

import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.agridetect.R;
import com.example.agridetect.models.ScanHistory;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HistoryAdapter extends
        RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder> {

    private List<ScanHistory> scanList = new ArrayList<>();
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(ScanHistory scan);
        void onItemLongClick(ScanHistory scan);
    }

    public HistoryAdapter(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setList(List<ScanHistory> list) {
        this.scanList = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_history, parent, false);
        return new HistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull HistoryViewHolder holder, int position) {
        holder.bind(scanList.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return scanList.size();
    }

    static class HistoryViewHolder extends RecyclerView.ViewHolder {

        ImageView ivThumbnail;
        TextView tvPlantName, tvSciName,
                tvDisease, tvConfidence, tvDate;

        private final SimpleDateFormat dateFormat =
                new SimpleDateFormat("dd MMM yyyy, hh:mm a",
                        Locale.getDefault());

        public HistoryViewHolder(@NonNull View itemView) {
            super(itemView);
            ivThumbnail  = itemView.findViewById(R.id.iv_thumbnail);
            tvPlantName  = itemView.findViewById(R.id.tv_plant_name);
            tvSciName    = itemView.findViewById(R.id.tv_sci_name);
            tvDisease    = itemView.findViewById(R.id.tv_disease);
            tvConfidence = itemView.findViewById(R.id.tv_confidence);
            tvDate       = itemView.findViewById(R.id.tv_date);
        }

        void bind(ScanHistory scan,
                  OnItemClickListener listener) {

            tvPlantName.setText(scan.getPlantName());
            tvSciName.setText(scan.getScientificName());
            tvConfidence.setText(
                    scan.getConfidence() + "% confidence");
            tvDate.setText(dateFormat.format(
                    new Date(scan.getScanDate())));

            tvDisease.setText(scan.getDiseaseStatus());
            if (scan.getDiseaseStatus().contains("Healthy")
                    || scan.getDiseaseStatus()
                    .contains("No Disease")) {
                tvDisease.setTextColor(
                        itemView.getContext()
                                .getColor(R.color.status_healthy));
            } else {
                tvDisease.setTextColor(
                        itemView.getContext()
                                .getColor(R.color.status_diseased));
            }

            if (scan.getImagePath() != null) {
                File imgFile = new File(scan.getImagePath());
                if (imgFile.exists()) {
                    ivThumbnail.setImageBitmap(
                            BitmapFactory.decodeFile(
                                    scan.getImagePath()));
                }
            }

            itemView.setOnClickListener(v ->
                    listener.onItemClick(scan));
            itemView.setOnLongClickListener(v -> {
                listener.onItemLongClick(scan);
                return true;
            });
        }
    }
}