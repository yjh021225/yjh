package com.happyhome.controller;

import com.happyhome.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.servlet.http.HttpSession;

@Controller
public class PageController {

    // 用户首页
    @GetMapping("/user/home")
    public String userHome(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 0) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return "user/home";
    }

    // 管理员首页
    @GetMapping("/admin/home")
    public String adminHome(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 1) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return "admin/home";
    }

    // 默认首页重定向到登录
    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    // 宠物浏览页面
    @GetMapping("/user/pets")
    public String userPets(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 0) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return "user/pets";
    }

    // 宠物详情页面
    @GetMapping("/user/pet/{id}")
    public String petDetail(@PathVariable Integer id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 0) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("petId", id);
        return "user/pet-detail";
    }

    // 领养申请页面
    @GetMapping("/user/apply/{petId}")
    public String applyPage(@PathVariable Integer petId, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 0) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("petId", petId);
        return "user/apply";
    }

    // 我的申请页面
    @GetMapping("/user/applications")
    public String myApplications(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 0) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return "user/applications";
    }

    // 个人信息页面
    @GetMapping("/user/profile")
    public String userProfile(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 0) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return "user/profile";
    }

    // 宠物管理页面（管理员）
    @GetMapping("/admin/pets")
    public String adminPets(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 1) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return "admin/pets";
    }

    // 添加宠物页面（管理员）
    @GetMapping("/admin/pets/add")
    public String addPet(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 1) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return "admin/pet-add";
    }

    // 编辑宠物页面（管理员）
    @GetMapping("/admin/pets/edit/{id}")
    public String editPet(@PathVariable Integer id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 1) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("petId", id);
        return "admin/pet-edit";
    }

    // 领养申请管理页面（管理员）
    @GetMapping("/admin/applications")
    public String adminApplications(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 1) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return "admin/applications";
    }

    // 申请审核页面（管理员）
    @GetMapping("/admin/applications/review/{id}")
    public String reviewApplication(@PathVariable Integer id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 1) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        model.addAttribute("applicationId", id);
        return "admin/application-review";
    }
    // 用户管理页面（管理员）
    @GetMapping("/admin/users")
    public String adminUsers(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null || user.getUserType() != 1) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return "admin/users";
    }
    // 注册页面
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }
}