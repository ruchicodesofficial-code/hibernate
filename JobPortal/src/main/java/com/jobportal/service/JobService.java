package com.jobportal.service;

import com.jobportal.entity.Job;

import java.util.List;

public interface JobService {
    void postJob(Job job);
    List<Job> getAllJobs();
    List<Job> getJobByRecruiter(int recruiterId);
    List<Job> searchJobs(String keyword);
}
