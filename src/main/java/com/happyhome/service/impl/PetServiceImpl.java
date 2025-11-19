package com.happyhome.service.impl;

import com.happyhome.entity.Pet;
import com.happyhome.mapper.PetMapper;
import com.happyhome.mapper.AdoptionApplicationMapper;
import com.happyhome.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetServiceImpl implements PetService {

    @Autowired
    private PetMapper petMapper;

    @Autowired
    private AdoptionApplicationMapper applicationMapper;

    @Override
    public List<Pet> getLatestPets(int limit) {
        return petMapper.findLatestPets(limit);
    }

    @Override
    public Pet getPetById(Integer petId) {
        return petMapper.findById(petId);
    }

    @Override
    public List<Pet> getAllPets() {
        return petMapper.findAll();
    }

    @Override
    public boolean addPet(Pet pet) {
        return petMapper.insert(pet) > 0;
    }

    @Override
    public boolean updatePet(Pet pet) {
        return petMapper.update(pet) > 0;
    }

    @Override
    public boolean deletePet(Integer petId) {
        try {
            // 先删除相关的领养申请记录
            applicationMapper.deleteByPetId(petId);
            // 再删除宠物
            return petMapper.deleteById(petId) > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}