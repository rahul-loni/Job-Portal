package com.example.nepal_job_portal.dao;


import androidx.room.*;

import com.example.nepal_job_portal.model.Application;

import java.util.List;

@Dao
public interface ApplicationDao {
    @Insert
    long insert(Application app);

    @Query("SELECT * FROM Application WHERE jobId = :jobId ORDER BY appliedAt DESC")
    List<Application> getApplicationsForJob(int jobId);

    @Query("SELECT * FROM Application WHERE userId = :userId ORDER BY appliedAt DESC")
    List<Application> getApplicationsByUser(String userId);
}

