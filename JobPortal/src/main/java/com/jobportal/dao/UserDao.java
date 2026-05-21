package com.jobportal.dao;

import com.jobportal.entity.User;

import java.util.List;

public interface UserDao {
    void saveUser(User user);
    User getUserById(int id);
    User getUserByEmail(String email);
    List<User> getAllUsers();
    void deleteUser(int id);
}
