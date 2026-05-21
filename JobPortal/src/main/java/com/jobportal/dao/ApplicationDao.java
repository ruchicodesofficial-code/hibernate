package com.jobportal.dao;

import com.jobportal.entity.Application;

import java.util.List;

public interface ApplicationDao {
    void applyJob(Application application);
    List<Application> getApplicationByUser(int userId);
    List<Application> getApplicationByJob(int jobId);
    void updateApplicationStatus(int applicationId,String status);
}
