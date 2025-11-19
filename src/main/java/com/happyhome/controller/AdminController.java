package com.happyhome.controller;

import com.happyhome.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.happyhome.service.PetService;
import com.happyhome.service.AdoptionApplicationService;
import com.happyhome.service.UserService;

import jakarta.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private PetService petService;

    @Autowired
    private AdoptionApplicationService applicationService;

    @Autowired
    private UserService userService;

    // 获取统计数据
    @GetMapping("/stats")
    public Map<String, Object> getStats(HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null || user.getUserType() != 1) {
                result.put("code", 401);
                result.put("message", "权限不足");
                return result;
            }

            Map<String, Object> stats = new HashMap<>();

            // 这里暂时用模拟数据，后面可以从数据库查询
            stats.put("totalPets", petService.getAllPets().size());
            stats.put("availablePets", petService.getAllPets().stream()
                    .filter(p -> p.getAdoptionStatus() == 0).count());
            stats.put("totalApplications", 0);
            stats.put("pendingApplications", 0);
            stats.put("totalUsers", 0);
            stats.put("activeUsers", 0);
            stats.put("adoptedPets", petService.getAllPets().stream()
                    .filter(p -> p.getAdoptionStatus() == 2).count());
            stats.put("adoptionRate", 0);

            result.put("code", 200);
            result.put("data", stats);
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "获取统计数据失败");
        }

        return result;
    }
}