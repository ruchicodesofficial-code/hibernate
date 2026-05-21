package com.jobportal.daoimpl;

import com.jobportal.config.HibernateUtil;
import com.jobportal.dao.UserSkillDao;
import com.jobportal.entity.User;
import com.jobportal.entity.UserSkill;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class UserSkillDaoImpl implements UserSkillDao {

    @Override
    public void saveUserSkill(UserSkill userSkill) {
        EntityManager em = HibernateUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            em.persist(userSkill);
            tx.commit();
        }catch (Exception e){
            if (tx.isActive())tx.rollback();
            throw new RuntimeException("Error while saving user skills: ",e);

        }finally {
            em.close();
        }
    }

    @Override
    public List<UserSkill> getSkillsByUser(int userId) {
        EntityManager em = HibernateUtil.getEntityManager();
        List<UserSkill> userSkill;
        try{
            TypedQuery<UserSkill> query = em.createQuery("SELECT us FROM UserSkill us WHERE us.user.id=:userId",UserSkill.class);
            query.setParameter("userId",userId);
            userSkill = query.getResultList();
        }finally {
            em.close();
        }
        return userSkill;
    }
}
