package com.jobportal.service.impl;

import com.jobportal.dao.JobDao;
import com.jobportal.daoimpl.JobDaoImpl;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.service.JobService;

import java.util.List;

import static com.jobportal.util.Constants.RECRUITER;

public class JobServiceImpl implements JobService {
private JobDao jobDao = new JobDaoImpl();
    @Override
    public void postJob(Job job) {
        User recruiter = job.getRecruiter();
        //Business Rule:Only Post Job
        if (recruiter==null||recruiter.getRole()==null||
        !recruiter.getRole().getName().equalsIgnoreCase(RECRUITER)){
            throw new RuntimeException("Only recruiter can post jobs...");

        }
        jobDao.saveJob(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobDao.getAllJobs();
    }

    @Override
    public List<Job> getJobByRecruiter(int recruiterId) {
        return jobDao.getJobByRecruiter(recruiterId);
    }

    @Override
    public List<Job> searchJobs(String keyword) {
        if (keyword==null||keyword.trim().isEmpty()){
            return jobDao.getAllJobs();
        }
        return jobDao.searchJobs(keyword);
    }
}
