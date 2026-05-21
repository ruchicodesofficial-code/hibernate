package com.jobportal.dao;

import com.jobportal.entity.Role;

public interface RoleDao {
    void saveRole(Role role);
    Role getRoleByName(String name);
}
