package com.happyhome.service.impl;

import com.happyhome.entity.User;
import com.happyhome.mapper.UserMapper;
import com.happyhome.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(String username, String password, Integer userType) {
        User user = userMapper.findByUsernameAndPassword(username, password);
        // 验证用户类型是否匹配
        if (user != null && !user.getUserType().equals(userType)) {
            return null;
        }
        return user;
    }

    @Override
    public boolean register(User user) {
        // 检查用户名是否已存在
        if (checkUsername(user.getUsername())) {
            return false;
        }
        user.setUserType(0); // 默认为普通用户
        user.setStatus(1);   // 默认状态为正常
        return userMapper.insert(user) > 0;
    }

    @Override
    public boolean checkUsername(String username) {
        return userMapper.findByUsername(username) != null;
    }

    @Override
    public boolean updateProfile(User user) {
        return userMapper.updateProfile(user) > 0;
    }

    @Override
    public boolean changePassword(Integer userId, String newPassword) {
        return userMapper.changePassword(userId, newPassword) > 0;
    }

    @Override
    public User getUserById(Integer userId) {
        return userMapper.findById(userId);
    }

    @Override
    public List<User> getAllUsers() {
        return userMapper.findAllUsers();
    }

    @Override
    public boolean updateUserStatus(Integer userId, Integer status) {
        return userMapper.updateStatus(userId, status) > 0;
    }

    @Override
    public boolean deleteUser(Integer userId) {
        return userMapper.deleteById(userId) > 0;
    }
}