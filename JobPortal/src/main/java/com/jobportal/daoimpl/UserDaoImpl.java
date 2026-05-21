package com.jobportal.daoimpl;

import com.jobportal.config.HibernateUtil;
import com.jobportal.dao.UserDao;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.exception.JobNotFoundException;
import com.jobportal.exception.UserNotFoundException;
import com.jobportal.util.ValidationUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

import javax.swing.text.html.parser.Entity;
import java.util.List;

import static com.jobportal.util.Constants.USER_NOT_FOUND;

public class UserDaoImpl implements UserDao {


    @Override
    public void saveUser(User user) {
        EntityManager em = HibernateUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            em.persist(user);
            tx.commit();
        }catch (Exception e){
            if (tx.isActive())tx.rollback();
            throw new RuntimeException("Error while saving user: ",e);

        }finally {
            em.close();
        }
    }

    @Override
    public User getUserById(int id) {
        EntityManager em = HibernateUtil.getEntityManager();
        User user;
        try{
            user = em.find(User.class,id);
            if (user==null){
                throw new JobNotFoundException( USER_NOT_FOUND+id);
            }
        }finally {
            em.close();
        }
        return user;
    }

    @Override
    public User getUserByEmail(String email) {
        ValidationUtil.validateGmail(email);
        EntityManager em = HibernateUtil.getEntityManager();
        User user;
        try{
            TypedQuery<User> query = em.createQuery("SELECT u FROM User u WHERE u.email=:email",User.class);
            query.setParameter("email",email);
            user = query.getSingleResult();
        }catch (NoResultException e){
            throw new UserNotFoundException(USER_NOT_FOUND+ email);
        }finally {
            em.close();
        }
        return user;

    }

    @Override
    public List<User> getAllUsers() {
        EntityManager em = HibernateUtil.getEntityManager();
        List<User> user;
        try{
            TypedQuery<User> query = em.createQuery("SELECT u FROM User u",User.class);

            user = query.getResultList();
        }finally {
            em.close();
        }
        return user;
    }

    @Override
    public void deleteUser(int id) {
        EntityManager em = HibernateUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            User user = em.find(User.class,id);
            if (user==null){
                throw new UserNotFoundException(USER_NOT_FOUND+id);
            }
            em.remove(user);
            tx.commit();
        }catch (Exception e){
            if (tx.isActive())tx.rollback();
            throw new RuntimeException("Error while saving user: ",e);

        }finally {
            em.close();
        }
    }
}
