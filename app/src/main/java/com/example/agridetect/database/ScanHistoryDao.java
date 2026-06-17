package com.example.agridetect.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.agridetect.models.ScanHistory;

import java.util.List;

@Dao
public interface ScanHistoryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ScanHistory scan);

    @Delete
    void delete(ScanHistory scan);

    @Query("SELECT * FROM scan_history ORDER BY scan_date DESC")
    LiveData<List<ScanHistory>> getAllScans();

    @Query("SELECT * FROM scan_history ORDER BY scan_date DESC LIMIT 5")
    LiveData<List<ScanHistory>> getRecentScans();

    @Query("DELETE FROM scan_history")
    void deleteAll();
}