package com.jobportal.service;

import com.jobportal.entity.User;

public interface UserService {
    User registerUser(User user);
    User loginUser(String email,String password);
    User getUserById(int id);
}
