package com.example.nepal_job_portal;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.nepal_job_portal.db.AppDatabase;
import com.example.nepal_job_portal.model.Application;
import com.example.nepal_job_portal.model.Job;
import com.google.firebase.auth.FirebaseAuth;

public class JobDetailActivity extends AppCompatActivity {

    TextView tvTitle, tvDesc;
    Button btnApply;
    int jobId;
    Job job;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_job_detail);


        tvTitle = findViewById(R.id.tvTitle);
        tvDesc = findViewById(R.id.tvDesc);
        btnApply = findViewById(R.id.btnApply);

        jobId = getIntent().getIntExtra("jobId", -1);
        job = AppDatabase.getInstance(this).jobDao().getJobById(jobId);

        if (job != null) {
            tvTitle.setText(job.title);
            tvDesc.setText(job.description);
        } else {
            tvTitle.setText("Job not found");
            tvDesc.setText("");
            btnApply.setEnabled(false);
        }
        btnApply.setOnClickListener(v -> {
            String uid = FirebaseAuth.getInstance().getUid();
            if (uid == null) {
                Toast.makeText(this, "Login required to apply", Toast.LENGTH_SHORT).show();
                return;
            }
            Application app = new Application();
            app.jobId = jobId;
            app.userId = uid;
            app.appliedAt = System.currentTimeMillis();
            AppDatabase.getInstance(this).applicationDao().insert(app);
            Toast.makeText(this, "Applied successfully", Toast.LENGTH_SHORT).show();
        });
    }
}