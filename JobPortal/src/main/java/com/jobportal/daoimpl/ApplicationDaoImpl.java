package com.jobportal.daoimpl;

import com.jobportal.config.HibernateUtil;
import com.jobportal.dao.ApplicationDao;
import com.jobportal.entity.Application;
import com.jobportal.entity.Job;
import com.jobportal.exception.ApplicationNotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class ApplicationDaoImpl implements ApplicationDao {

    @Override
    public void applyJob(Application application) {
        EntityManager em = HibernateUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            em.persist(application);
            tx.commit();
        }catch (Exception e){
            if (tx.isActive())tx.rollback();
            throw new RuntimeException("Error while applying for job: ",e);

        }finally {
            em.close();
        }

    }

    @Override
    public List<Application> getApplicationByUser(int userId) {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Application>application;
        try{
            TypedQuery<Application> query = em.createQuery("SELECT a FROM Application a WHERE a.user.id=:uid",Application.class);
            query.setParameter("uid",userId);
            application = query.getResultList();
        }finally {
            em.close();
        }
        return application;
    }

    @Override
    public List<Application> getApplicationByJob(int jobId) {
        EntityManager em = HibernateUtil.getEntityManager();
        List<Application> applications;
        try{
            TypedQuery<Application> query = em.createQuery("SELECT a FROM Application a WHERE a.job.id=:jid",Application.class);
            query.setParameter("jid",jobId);
            applications = query.getResultList();

        }finally {
            em.close();
        }
        return applications;
    }

    @Override
    public void updateApplicationStatus(int applicationId, String status) {
        EntityManager em = HibernateUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{tx.begin();
            Application application = em.find(Application.class,applicationId);
            if (application==null)throw new ApplicationNotFoundException("Application not found."+applicationId);

        }catch (Exception e){
            if (tx.isActive())tx.rollback();
            throw new RuntimeException("Error while updating application status",e);
        }
        finally {
            em.close();
        }

    }
}
