package com.example.nepal_job_portal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nepal_job_portal.db.AppDatabase;
import com.example.nepal_job_portal.model.Job;
import com.google.firebase.auth.FirebaseAuth;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rvJobs;
    Button btnAddJob, btnDashboard, btnLogout, btnLoadMore;
    JobAdapter adapter;
    int offset = 0;
    final int limit = 5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        rvJobs = findViewById(R.id.rvJobs);
        btnAddJob = findViewById(R.id.btnAddJob);
        btnDashboard = findViewById(R.id.btnDashboard);
        btnLogout = findViewById(R.id.btnLogout);
        btnLoadMore = findViewById(R.id.btnLoadMore);

        adapter = new JobAdapter(new ArrayList<>(), job -> {
            Intent i = new Intent(MainActivity.this, JobDetailActivity.class);
            i.putExtra("jobId", job.id);
            startActivity(i);
        });

        rvJobs.setLayoutManager(new LinearLayoutManager(this));
        rvJobs.setAdapter(adapter);

        loadJobs();

        btnLoadMore.setOnClickListener(v -> {
            offset += limit;
            loadJobs();
        });
        btnAddJob.setOnClickListener(v -> startActivity(new Intent(this, AddJobActivity.class)));
        btnDashboard.setOnClickListener(v -> startActivity(new Intent(this, CompanyDashboardActivity.class)));
        btnLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

}
    private void loadJobs() {
        List<Job> jobs = AppDatabase.getInstance(this).jobDao().getJobsPaged(limit, offset);
        adapter.addJobs(jobs);
        if (jobs.isEmpty() && offset == 0) {
            Toast.makeText(this, "No jobs found. Companies can add jobs.", Toast.LENGTH_SHORT).show();
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        // refresh first page on resume
        offset = 0;
        adapter.clearAndAdd(AppDatabase.getInstance(this).jobDao().getJobsPaged(limit, 0));
    }
}