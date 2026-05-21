package com.jobportal.service.impl;


import com.jobportal.Main.App;
import com.jobportal.dao.ApplicationDao;
import com.jobportal.daoimpl.ApplicationDaoImpl;
import com.jobportal.entity.Application;
import com.jobportal.service.ApplicationService;

import java.util.List;

public class ApplicationServiceImpl implements ApplicationService {
private ApplicationDao applicationDao = new ApplicationDaoImpl();
    @Override
    public void applyForJob(Application application) {
        List<Application> existingApps = applicationDao.getApplicationByUser(application.getUser().getId());
        for (Application app :existingApps){
            if (app.getJob().getId()==application.getUser().getId()){
                throw new RuntimeException("You have already applied fir this job");
            }
        }
        applicationDao.applyJob(application);
    }

    @Override
    public List<Application> getApplicationByUser(int userId) {
        return applicationDao.getApplicationByUser(userId);
    }

    @Override
    public List<Application> getApplicationByJob(int jobId) {
        return applicationDao.getApplicationByJob(jobId);
    }

    @Override
    public void updateApplicationStatus(int applicationId, String status) {
        if (!status.equalsIgnoreCase("APPLIED")||status.equalsIgnoreCase("SHORTLISTED")||status.equalsIgnoreCase("HIRED")){
            throw new RuntimeException("Invalid status!!");
        }
        applicationDao.updateApplicationStatus(applicationId,status);
    }
}
