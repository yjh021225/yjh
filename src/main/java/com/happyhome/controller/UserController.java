package com.happyhome.controller;

import com.happyhome.entity.User;
import com.happyhome.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // 显示登录页面
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // 登录接口
    @PostMapping("/api/user/login")
    @ResponseBody
    public Map<String, Object> login(@RequestBody Map<String, Object> params, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        String username = (String) params.get("username");
        String password = (String) params.get("password");
        Integer userType = (Integer) params.get("userType");

        User user = userService.login(username, password, userType);

        if (user != null) {
            // 登录成功，保存用户信息到session
            session.setAttribute("user", user);
            result.put("code", 200);
            result.put("message", "登录成功");
        } else {
            result.put("code", 400);
            result.put("message", "用户名、密码或用户类型错误");
        }

        return result;
    }

    // 退出登录
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
    // 更新个人信息
    @PostMapping("/api/user/update")
    @ResponseBody
    public Map<String, Object> updateProfile(@RequestBody User user, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User currentUser = (User) session.getAttribute("user");
            if (currentUser == null) {
                result.put("code", 401);
                result.put("message", "请先登录");
                return result;
            }

            // 只更新允许修改的字段
            user.setUserId(currentUser.getUserId());
            user.setUsername(currentUser.getUsername());
            user.setUserType(currentUser.getUserType());
            user.setStatus(currentUser.getStatus());

            boolean success = userService.updateProfile(user);
            if (success) {
                // 更新session中的用户信息
                User updatedUser = userService.getUserById(currentUser.getUserId());
                session.setAttribute("user", updatedUser);

                result.put("code", 200);
                result.put("message", "更新成功");
            } else {
                result.put("code", 400);
                result.put("message", "更新失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
        }

        return result;
    }

    // 修改密码
    @PostMapping("/api/user/changePassword")
    @ResponseBody
    public Map<String, Object> changePassword(@RequestBody Map<String, String> params, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User currentUser = (User) session.getAttribute("user");
            if (currentUser == null) {
                result.put("code", 401);
                result.put("message", "请先登录");
                return result;
            }

            String oldPassword = params.get("oldPassword");
            String newPassword = params.get("newPassword");

            // 验证旧密码
            if (!currentUser.getPassword().equals(oldPassword)) {
                result.put("code", 400);
                result.put("message", "旧密码错误");
                return result;
            }

            boolean success = userService.changePassword(currentUser.getUserId(), newPassword);
            if (success) {
                result.put("code", 200);
                result.put("message", "密码修改成功，请重新登录");
                session.invalidate();
            } else {
                result.put("code", 400);
                result.put("message", "密码修改失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "修改失败：" + e.getMessage());
        }

        return result;
    }
    // 获取所有用户（管理员）
    @GetMapping("/api/user/all")
    @ResponseBody
    public Map<String, Object> getAllUsers(HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null || user.getUserType() != 1) {
                result.put("code", 401);
                result.put("message", "权限不足");
                return result;
            }

            List<User> users = userService.getAllUsers();
            result.put("code", 200);
            result.put("data", users);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "获取用户列表失败");
        }

        return result;
    }

    // 更新用户状态（管理员）
    @PostMapping("/api/user/updateStatus")
    @ResponseBody
    public Map<String, Object> updateUserStatus(@RequestBody Map<String, Integer> params, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null || user.getUserType() != 1) {
                result.put("code", 401);
                result.put("message", "权限不足");
                return result;
            }

            Integer userId = params.get("userId");
            Integer status = params.get("status");

            boolean success = userService.updateUserStatus(userId, status);
            if (success) {
                result.put("code", 200);
                result.put("message", "操作成功");
            } else {
                result.put("code", 400);
                result.put("message", "操作失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "操作失败：" + e.getMessage());
        }

        return result;
    }

    // 删除用户（管理员）
    @DeleteMapping("/api/user/delete/{id}")
    @ResponseBody
    public Map<String, Object> deleteUser(@PathVariable Integer id, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null || user.getUserType() != 1) {
                result.put("code", 401);
                result.put("message", "权限不足");
                return result;
            }

            // 不能删除自己
            if (user.getUserId().equals(id)) {
                result.put("code", 400);
                result.put("message", "不能删除当前登录的管理员账号");
                return result;
            }

            boolean success = userService.deleteUser(id);
            if (success) {
                result.put("code", 200);
                result.put("message", "删除成功");
            } else {
                result.put("code", 400);
                result.put("message", "删除失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
        }

        return result;
    }
    // 用户注册
    @PostMapping("/api/user/register")
    @ResponseBody
    public Map<String, Object> register(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>();

        try {
            // 验证用户名长度
            if (user.getUsername() == null || user.getUsername().length() < 4 || user.getUsername().length() > 20) {
                result.put("code", 400);
                result.put("message", "用户名长度应为4-20个字符");
                return result;
            }

            // 验证密码长度
            if (user.getPassword() == null || user.getPassword().length() < 6 || user.getPassword().length() > 20) {
                result.put("code", 400);
                result.put("message", "密码长度应为6-20个字符");
                return result;
            }

            // 验证真实姓名
            if (user.getRealName() == null || user.getRealName().length() < 2 || user.getRealName().length() > 10) {
                result.put("code", 400);
                result.put("message", "真实姓名长度应为2-10个字符");
                return result;
            }

            // 验证手机号
            if (user.getPhone() == null || !user.getPhone().matches("^[0-9]{11}$")) {
                result.put("code", 400);
                result.put("message", "请输入正确的11位手机号");
                return result;
            }

            boolean success = userService.register(user);
            if (success) {
                result.put("code", 200);
                result.put("message", "注册成功");
            } else {
                result.put("code", 400);
                result.put("message", "用户名已存在");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "注册失败：" + e.getMessage());
        }

        return result;
    }
}
