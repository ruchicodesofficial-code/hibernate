package com.jobportal.service.impl;

import com.jobportal.dao.UserDao;
import com.jobportal.daoimpl.UserDaoImpl;
import com.jobportal.entity.User;
import com.jobportal.exception.UserNotFoundException;
import com.jobportal.service.UserService;

public class UserServiceImpl implements UserService {
private UserDao userDao = new UserDaoImpl();
    @Override
    public User registerUser(User user) {
        try{
            userDao.getUserByEmail(user.getEmail());
            throw new RuntimeException("Email already exists....");
        }catch (UserNotFoundException e){
            userDao.saveUser(user);
        }
        return user;
    }

    @Override
    public User loginUser(String email, String password) {
        User user = userDao.getUserByEmail(email);
        if (!user.getPassword().equalsIgnoreCase(password)){
            throw new RuntimeException("Invalid password");
        }
        return user;
    }

    @Override
    public User getUserById(int id) {
        return userDao.getUserById(id);
    }
}
