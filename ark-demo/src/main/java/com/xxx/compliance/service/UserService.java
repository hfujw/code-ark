package com.xxx.compliance.service;

import com.xxx.compliance.entity.User;

import java.util.List;

public interface UserService {
    User login(String username, String password);
    User register(User user);
    User getUserById(Long id);
    User getUserByUsername(String username);
    List<User> getAllUsers();
    int updateUser(User user);
    int deleteUser(Long id);
}
