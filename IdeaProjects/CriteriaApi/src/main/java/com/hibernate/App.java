package com.hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        //step1 
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");
        EntityManager em = emf.createEntityManager();
        //step 2
        em.getTransaction().begin();
        em.persist(new Employee("Ruchi",20000,"IT"));
        em.persist(new Employee("Prachi",250000,"HR"));
        em.persist(new Employee("Siya",350000,"Sales"));
        em.getTransaction().commit();
        //criteria api starts
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
        Root<Employee> root = cq.from(Employee.class);
        //condition salary>20000
        Predicate condition = cb.gt(root.get("salary"),20000);
        cq.select(root).where(condition);
        List<Employee> employeeList = em.createQuery(cq).getResultList();
        //output
        System.out.println("Employees with salary>20000: ");
        for(Employee e:employeeList){
            System.out.println(e.getName()+"- "+e.getSalary());
        }

        em.close();
        emf.close();


    }
}
