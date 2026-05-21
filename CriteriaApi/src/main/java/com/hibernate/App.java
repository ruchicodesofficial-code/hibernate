package com.hibernate;

import com.hibernate.dao.EmployeeDao;
import com.hibernate.dao.EmployeeDaoImpl;
import com.hibernate.entity.Employee;

public class App
{
    public static void main( String[] args )
    {
Employee emp = new Employee();
emp.setName("Priti");
        EmployeeDao dao = new EmployeeDaoImpl();
        dao.saveEmployee(emp);

    }
}
