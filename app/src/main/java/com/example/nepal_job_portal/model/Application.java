package com.example.nepal_job_portal.model;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Application {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public int jobId;
    public String userId; // Firebase UID who applied
    public long appliedAt;

    public Application() {}
}

