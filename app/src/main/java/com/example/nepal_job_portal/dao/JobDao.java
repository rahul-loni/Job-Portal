package com.example.nepal_job_portal.dao;


import androidx.room.*;

import com.example.nepal_job_portal.model.Job;

import java.util.List;

@Dao
public interface JobDao {
    @Insert
    long insert(Job job);

    @Update
    void update(Job job);

    @Delete
    void delete(Job job);

    @Query("SELECT * FROM Job ORDER BY id DESC LIMIT :limit OFFSET :offset")
    List<Job> getJobsPaged(int limit, int offset);

    @Query("SELECT * FROM Job WHERE companyId = :companyId ORDER BY id DESC")
    List<Job> getJobsByCompany(String companyId);

    @Query("SELECT * FROM Job WHERE id = :id LIMIT 1")
    Job getJobById(int id);
}

