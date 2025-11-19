package com.happyhome.controller;

import com.happyhome.entity.Pet;
import com.happyhome.entity.User;
import com.happyhome.mapper.PetMapper;
import com.happyhome.service.PetService;
import com.happyhome.util.FileUploadUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pet")
public class PetController {

    @Autowired
    private PetService petService;

    @Autowired
    private PetMapper petMapper;

    // 获取最新宠物列表
    @GetMapping("/latest")
    public Map<String, Object> getLatestPets() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Pet> pets = petService.getLatestPets(6);
            result.put("code", 200);
            result.put("data", pets);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取宠物列表失败");
        }
        return result;
    }

    // 获取所有宠物列表
    @GetMapping("/all")
    public Map<String, Object> getAllPets() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Pet> pets = petService.getAllPets();
            result.put("code", 200);
            result.put("data", pets);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取宠物列表失败");
        }
        return result;
    }

    // 获取宠物详情
    @GetMapping("/{id}")
    public Map<String, Object> getPetDetail(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Pet pet = petService.getPetById(id);
            if (pet != null) {
                result.put("code", 200);
                result.put("data", pet);
            } else {
                result.put("code", 404);
                result.put("message", "宠物不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取宠物详情失败");
        }
        return result;
    }

    // 上传宠物图片
    @PostMapping("/upload-image")
    public Map<String, Object> uploadImage(@RequestParam("file") MultipartFile file) {
        Map<String, Object> result = new HashMap<>();

        try {
            String imageUrl = FileUploadUtil.uploadFile(file);
            if (imageUrl != null) {
                result.put("code", 200);
                result.put("url", imageUrl);
                result.put("message", "上传成功");
            } else {
                result.put("code", 400);
                result.put("message", "上传失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "上传失败：" + e.getMessage());
        }

        return result;
    }

    // 添加宠物（管理员）
    @PostMapping("/add")
    public Map<String, Object> addPet(@RequestBody Map<String, Object> params, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null || user.getUserType() != 1) {
                result.put("code", 401);
                result.put("message", "权限不足");
                return result;
            }

            // 构建宠物对象
            Pet pet = new Pet();
            pet.setPetName((String) params.get("petName"));
            pet.setPetType((String) params.get("petType"));
            pet.setBreed((String) params.get("breed"));

            if (params.get("age") != null && !params.get("age").toString().isEmpty()) {
                pet.setAge(new BigDecimal(params.get("age").toString()));
            }

            pet.setGender((String) params.get("gender"));

            if (params.get("weight") != null && !params.get("weight").toString().isEmpty()) {
                pet.setWeight(new BigDecimal(params.get("weight").toString()));
            }

            pet.setColor((String) params.get("color"));
            pet.setHealthStatus((String) params.get("healthStatus"));
            pet.setIsSterilized((Integer) params.get("isSterilized"));
            pet.setIsVaccinated((Integer) params.get("isVaccinated"));
            pet.setCharacterDesc((String) params.get("characterDesc"));
            pet.setPublisherId(user.getUserId());
            pet.setAdoptionStatus(0);

            // 保存宠物基本信息
            boolean success = petService.addPet(pet);

            if (success) {
                // 保存图片信息
                List<String> images = (List<String>) params.get("images");
                if (images != null && !images.isEmpty()) {
                    for (int i = 0; i < images.size(); i++) {
                        Integer isCover = (i == 0) ? 1 : 0; // 第一张为封面
                        petMapper.insertImage(pet.getPetId(), images.get(i), isCover);
                    }
                }

                result.put("code", 200);
                result.put("message", "添加成功");
            } else {
                result.put("code", 400);
                result.put("message", "添加失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("code", 500);
            result.put("message", "添加失败：" + e.getMessage());
        }

        return result;
    }

    // 更新宠物（管理员）
    @PostMapping("/update")
    public Map<String, Object> updatePet(@RequestBody Pet pet, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null || user.getUserType() != 1) {
                result.put("code", 401);
                result.put("message", "权限不足");
                return result;
            }

            boolean success = petService.updatePet(pet);
            if (success) {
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

    // 删除宠物（管理员）
    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deletePet(@PathVariable Integer id, HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        try {
            User user = (User) session.getAttribute("user");
            if (user == null || user.getUserType() != 1) {
                result.put("code", 401);
                result.put("message", "权限不足");
                return result;
            }

            boolean success = petService.deletePet(id);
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

    // 获取宠物封面图
    @GetMapping("/{id}/cover")
    public Map<String, Object> getPetCover(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        try {
            String coverUrl = petMapper.findCoverImage(id);
            result.put("code", 200);
            result.put("url", coverUrl);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取封面图失败");
        }
        return result;
    }

    // 获取宠物所有图片
    @GetMapping("/{id}/images")
    public Map<String, Object> getPetImages(@PathVariable Integer id) {
        Map<String, Object> result = new HashMap<>();
        try {
            List<String> images = petMapper.findAllImages(id);
            result.put("code", 200);
            result.put("images", images);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取图片列表失败");
        }
        return result;
    }
}