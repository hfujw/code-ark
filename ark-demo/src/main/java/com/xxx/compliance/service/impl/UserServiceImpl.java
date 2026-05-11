package com.xxx.compliance.service.impl;

import com.xxx.compliance.entity.User;
import com.xxx.compliance.mapper.UserMapper;
import com.xxx.compliance.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    public User login(String username, String password) {
        User user = userMapper.selectByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
    
    @Override
    public User register(User user) {
        // 检查用户名是否已存在
        if (userMapper.selectByUsername(user.getUsername()) != null) {
            return null;
        }
        // 设置创建和更新时间
        user.setCreatedAt(new Date());
        user.setUpdatedAt(new Date());
        // 强制设置默认角色
        user.setRole("user");
        // 插入用户数据
        if (userMapper.insert(user) > 0) {
            return user;
        }
        return null;
    }
    
    @Override
    public User getUserById(Long id) {
        return userMapper.selectById(id);
    }
    
    @Override
    public User getUserByUsername(String username) {
        return userMapper.selectByUsername(username);
    }
    
    @Override
    public List<User> getAllUsers() {
        return userMapper.selectAll();
    }
    
    @Override
    public int updateUser(User user) {
        // 更新时间
        user.setUpdatedAt(new Date());
        return userMapper.update(user);
    }
    
    @Override
    public int deleteUser(Long id) {
        return userMapper.delete(id);
    }
}
