package com.happyhome.controller;

import com.happyhome.entity.AdoptionApplication;
import com.happyhome.entity.User;
import com.happyhome.service.AdoptionApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/application")
public class AdoptionApplicationController {

    @Autowired
    private AdoptionApplicationService applicationService;

    // 提交领养申请
    @PostMapping("/submit")
    public Map<String, Object> submitApplication(@RequestBody AdoptionApplication application,
                                                 HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                result.put("code", 401);
                result.put("message", "请先登录");
                return result;
            }

            application.setUserId(user.getUserId());

            boolean success = applicationService.submitApplication(application);
            if (success) {
                result.put("code", 200);
                result.put("message", "申请提交成功，请等待审核");
            } else {
                result.put("code", 400);
                result.put("message", "您已经申请过该宠物，请勿重复申请");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "提交失败：" + e.getMessage());
        }

        return result;
    }

    // 获取用户的申请列表
    @GetMapping("/my")
    public Map<String, Object> getMyApplications(HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                result.put("code", 401);
                result.put("message", "请先登录");
                return result;
            }

            List<Map<String, Object>> applications = applicationService.getUserApplications(user.getUserId());
            result.put("code", 200);
            result.put("data", applications);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "获取申请列表失败：" + e.getMessage());
        }

        return result;
    }

    // 检查是否已经申请过
    @GetMapping("/check/{petId}")
    public Map<String, Object> checkApplied(@PathVariable Integer petId, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                result.put("code", 401);
                result.put("message", "请先登录");
                return result;
            }

            boolean hasApplied = applicationService.hasApplied(user.getUserId(), petId);
            result.put("code", 200);
            result.put("hasApplied", hasApplied);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "检查失败");
        }

        return result;
    }

    // 获取所有申请列表（管理员）
    @GetMapping("/all")
    public Map<String, Object> getAllApplications(HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null || user.getUserType() != 1) {
                result.put("code", 401);
                result.put("message", "权限不足");
                return result;
            }

            List<Map<String, Object>> applications = applicationService.getAllApplications();
            result.put("code", 200);
            result.put("data", applications);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "获取申请列表失败");
        }

        return result;
    }

    // 获取申请详情（管理员）
    @GetMapping("/detail/{id}")
    public Map<String, Object> getApplicationDetail(@PathVariable Integer id, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null || user.getUserType() != 1) {
                result.put("code", 401);
                result.put("message", "权限不足");
                return result;
            }

            AdoptionApplication application = applicationService.getApplicationById(id);
            result.put("code", 200);
            result.put("data", application);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "获取申请详情失败");
        }

        return result;
    }

    // 审核申请（管理员）
    @PostMapping("/review")
    public Map<String, Object> reviewApplication(@RequestBody Map<String, Object> params, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null || user.getUserType() != 1) {
                result.put("code", 401);
                result.put("message", "权限不足");
                return result;
            }

            Integer applicationId = (Integer) params.get("applicationId");
            Integer status = (Integer) params.get("status");
            String comment = (String) params.get("comment");

            boolean success = applicationService.reviewApplication(applicationId, status, comment, user.getUserId());
            if (success) {
                result.put("code", 200);
                result.put("message", "审核成功");
            } else {
                result.put("code", 400);
                result.put("message", "审核失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "审核失败：" + e.getMessage());
        }

        return result;
    }
}