package com.example.nepal_job_portal;


import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nepal_job_portal.model.Job;

import java.util.List;

public class JobAdapter extends RecyclerView.Adapter<JobAdapter.VH> {
    private List<Job> jobs;
    private OnJobClick listener;

    public interface OnJobClick {
        void onClick(Job job);
    }

    public JobAdapter(List<Job> jobs, OnJobClick listener) {
        this.jobs = jobs;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_job, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Job job = jobs.get(position);
        holder.title.setText(job.title);
        holder.desc.setText(job.description);
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onClick(job);
        });
    }

    @Override
    public int getItemCount() {
        return jobs.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView title, desc;
        VH(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.job_title);
            desc = itemView.findViewById(R.id.job_desc);
        }
    }

    // helper to append
    public void addJobs(List<Job> more) {
        if (more == null || more.isEmpty()) return;
        int start = jobs.size();
        jobs.addAll(more);
        notifyItemRangeInserted(start, more.size());
    }

    public void clearAndAdd(List<Job> firstPage) {
        jobs.clear();
        if (firstPage != null) jobs.addAll(firstPage);
        notifyDataSetChanged();
    }
}
