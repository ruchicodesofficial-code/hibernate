package com.jobportal.daoimpl;

import com.jobportal.config.HibernateUtil;
import com.jobportal.dao.RoleDao;
import com.jobportal.entity.Job;
import com.jobportal.entity.Role;
import com.jobportal.exception.RoleNotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class RoleDaoImpl implements RoleDao {

    @Override
    public void saveRole(Role role) {
        EntityManager em = HibernateUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
            tx.begin();
            em.persist(role);
            tx.commit();
        }catch (Exception e){
            if (tx.isActive())tx.rollback();
            throw new RuntimeException("Error while saving role: ",e);

        }finally {
            em.close();
        }
    }

    @Override
    public Role getRoleByName(String name) {

        EntityManager em = HibernateUtil.getEntityManager();
        try{
          Role roles = em.createQuery("SELECT r FROM Role r WHERE r.name=:name",Role.class)
                    .setParameter("name",name)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
            if (roles==null){
                throw new RoleNotFoundException("Role not found: "+name);
            }
            return roles;
        }finally {
            em.close();
        }

    }
}