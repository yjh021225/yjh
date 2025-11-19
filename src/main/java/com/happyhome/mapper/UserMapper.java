package com.happyhome.mapper;

import com.happyhome.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {

    // 根据用户名和密码查询用户
    User findByUsernameAndPassword(@Param("username") String username,
                                   @Param("password") String password);

    // 根据用户名查询用户
    User findByUsername(@Param("username") String username);

    // 插入用户
    int insert(User user);

    // 更新用户信息
    int updateProfile(User user);

    // 修改密码
    int changePassword(@Param("userId") Integer userId, @Param("newPassword") String newPassword);

    // 根据ID查询用户
    User findById(@Param("userId") Integer userId);

    // 查询所有用户
    List<User> findAllUsers();

    // 更新用户状态
    int updateStatus(@Param("userId") Integer userId, @Param("status") Integer status);

    // 删除用户
    int deleteById(@Param("userId") Integer userId);
}