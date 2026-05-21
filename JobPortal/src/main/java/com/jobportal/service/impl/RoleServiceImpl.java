package com.jobportal.service.impl;

import com.jobportal.dao.RoleDao;
import com.jobportal.daoimpl.RoleDaoImpl;
import com.jobportal.entity.Role;
import com.jobportal.exception.RoleNotFoundException;
import com.jobportal.service.RoleService;

import java.util.List;

public class RoleServiceImpl implements RoleService {
private RoleDao roleDao = new RoleDaoImpl();

    @Override
    public void addRole(Role role) {
        if (role==null||role.getName()==null){
            throw new RuntimeException("Role cannot be null.");
        }
        try{
            roleDao.getRoleByName(role.getName());
        throw new RuntimeException("Role already exists.....");
        }catch (RoleNotFoundException e){
            roleDao.saveRole(role);
        }
    }

    @Override
    public Role getRoleByName(String name) {
        return roleDao.getRoleByName(name);
    }
}
