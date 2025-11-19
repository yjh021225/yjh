package com.happyhome.service;

import com.happyhome.entity.Pet;
import java.util.List;

public interface PetService {

    // 获取最新的宠物列表
    List<Pet> getLatestPets(int limit);

    // 根据ID获取宠物详情
    Pet getPetById(Integer petId);

    // 获取所有宠物
    List<Pet> getAllPets();
    // 添加宠物
    boolean addPet(Pet pet);

    // 更新宠物
    boolean updatePet(Pet pet);

    // 删除宠物
    boolean deletePet(Integer petId);
}