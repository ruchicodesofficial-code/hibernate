package com.jobportal.daoimpl;

import com.jobportal.config.HibernateUtil;
import com.jobportal.dao.JobDao;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.exception.JobNotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class JobDaoImpl implements JobDao {

    @Override
    public void saveJob(Job job) {
        EntityManager em = HibernateUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            em.persist(job);
            tx.commit();
        }catch (Exception e){
            if (tx.isActive())tx.rollback();
            throw new RuntimeException("Error while saving user: ",e);

        }finally {
            em.close();
        }
    }

    @Override
    public Job getJobById(int id) {
        EntityManager em = HibernateUtil.getEntityManager();
        Job job;
        try{
            job = em.find(Job.class,id);
            if (job==null){
                throw new JobNotFoundException("Job not found with id: "+id);
            }
        }finally {
            em.close();
        }
        return job;
    }

    @Override
    public List<Job> getAllJobs() {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Job> jobs;
        try{
            TypedQuery<Job> query = em.createQuery("SELECT j FROM Job j",Job.class);

            jobs = query.getResultList();
        }finally {
            em.close();
        }
        return jobs;
    }

    @Override
    public List<Job> getJobByRecruiter(int recruiterId) {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Job> jobs;
        try{
            TypedQuery<Job> query = em.createQuery("SELECT j FROM Job WHERE j.recruiter.id=:rid",Job.class);
            query.setParameter("rid",recruiterId);
            jobs = query.getResultList();
        }finally {
            em.close();
        }
        return jobs;
    }

    @Override
    public List<Job> searchJobs(String keyword) {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Job> jobs;
        try{
            TypedQuery<Job> query = em.createQuery("SELECT j FROM Job j WHERE LOWER(j.title)LIKE LOWER(:keyword)"+"OR LOWER(j.description)LIKE LOWER(:keyword)",Job.class);
            query.setParameter("keyword","%"+keyword+"%");
            jobs = query.getResultList();
        }finally {
            em.close();
        }
        return jobs;
    }
}
