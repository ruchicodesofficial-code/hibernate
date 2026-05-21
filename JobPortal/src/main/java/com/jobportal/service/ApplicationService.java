package com.jobportal.service;

import com.jobportal.entity.Application;

import java.util.List;

public interface ApplicationService {
    void applyForJob(Application application);
    List<Application> getApplicationByUser(int userId);
    List<Application> getApplicationByJob(int jobId);
    void updateApplicationStatus(int applicationId,String status);
}
