package com.example.nepal_job_portal.db;


import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.nepal_job_portal.dao.ApplicationDao;
import com.example.nepal_job_portal.dao.JobDao;
import com.example.nepal_job_portal.model.Application;
import com.example.nepal_job_portal.model.Job;


@Database(entities = {Job.class, Application.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase INSTANCE;

    public abstract JobDao jobDao();
    public abstract ApplicationDao applicationDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                AppDatabase.class, "job_portal_db")
                        // for simplicity in this example allow main thread (ok for small, test apps)
                        .allowMainThreadQueries()
                        .fallbackToDestructiveMigration()
                        .build();
            }
        }
        return INSTANCE;
    }
}

