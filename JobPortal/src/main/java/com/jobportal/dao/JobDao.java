package com.jobportal.dao;

import com.jobportal.entity.Job;

import java.util.List;

public interface JobDao {
    void saveJob(Job job);
    Job getJobById(int id);
    List<Job> getAllJobs();
    List<Job> getJobByRecruiter(int recruiterId);
    List<Job> searchJobs(String keyword);

}
