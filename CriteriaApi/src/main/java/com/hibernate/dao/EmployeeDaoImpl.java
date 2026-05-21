package com.hibernate.dao;

import com.hibernate.entity.Employee;

public class EmployeeDaoImpl implements EmployeeDao{
    @Override
    public void saveEmployee(Employee emp) {
        System.out.println("Employee saved in database");
    }

    @Override
    public Employee getEmployeeById(int id) {
        System.out.println("Fetching employee with id: "+id);
        return null;
    }
}
