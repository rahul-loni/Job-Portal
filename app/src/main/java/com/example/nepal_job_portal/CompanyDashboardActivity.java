package com.example.nepal_job_portal;

import android.os.Bundle;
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

import java.util.List;

public class CompanyDashboardActivity extends AppCompatActivity {

    RecyclerView rvMyJobs;
    JobAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_company_dashboard);


        rvMyJobs = findViewById(R.id.rvMyJobs);
        rvMyJobs.setLayoutManager(new LinearLayoutManager(this));

        String uid = FirebaseAuth.getInstance().getUid();
        if (uid == null) {
            Toast.makeText(this, "Login required", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        List<Job> myJobs = AppDatabase.getInstance(this).jobDao().getJobsByCompany(uid);
        adapter = new JobAdapter(myJobs, job -> {
            // on click can show applications or edit/delete
            Toast.makeText(this, "Click job id: " + job.id, Toast.LENGTH_SHORT).show();
        });
        rvMyJobs.setAdapter(adapter);
    }
}