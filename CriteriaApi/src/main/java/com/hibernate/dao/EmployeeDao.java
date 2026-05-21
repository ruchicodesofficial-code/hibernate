package com.hibernate.dao;

import com.hibernate.entity.Employee;

public interface EmployeeDao {
    void saveEmployee(Employee emp);
    Employee getEmployeeById(int id);

}
