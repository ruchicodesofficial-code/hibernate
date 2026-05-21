package com.jobportal.service;

import com.jobportal.entity.Role;

import java.util.List;

public interface RoleService {
    void addRole(Role role);
    Role getRoleByName(String name);
}
