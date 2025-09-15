package com.example.nepal_job_portal.model;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Job {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String title;
    public String description;
    public String companyId; // Firebase UID

    public Job() {}

    public Job(String title, String description, String companyId) {
        this.title = title;
        this.description = description;
        this.companyId = companyId;
    }
}

