package com.happyhome.service;

import com.happyhome.entity.User;
import java.util.List;

public interface UserService {

    // 用户登录
    User login(String username, String password, Integer userType);

    // 用户注册
    boolean register(User user);

    // 检查用户名是否存在
    boolean checkUsername(String username);

    // 更新用户信息
    boolean updateProfile(User user);

    // 修改密码
    boolean changePassword(Integer userId, String newPassword);

    // 根据ID获取用户
    User getUserById(Integer userId);

    // 获取所有用户（管理员）
    List<User> getAllUsers();

    // 更新用户状态
    boolean updateUserStatus(Integer userId, Integer status);

    // 删除用户
    boolean deleteUser(Integer userId);
}