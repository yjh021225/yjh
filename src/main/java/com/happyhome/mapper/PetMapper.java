package com.happyhome.mapper;

import com.happyhome.entity.Pet;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface PetMapper {

    // 查询最新的宠物（用于首页展示）
    List<Pet> findLatestPets(@Param("limit") int limit);

    // 根据ID查询宠物
    Pet findById(@Param("petId") Integer petId);

    // 查询所有宠物（带分页）
    List<Pet> findAll();

    // 插入宠物
    int insert(Pet pet);

    // 更新宠物
    int update(Pet pet);

    // 删除宠物
    int deleteById(@Param("petId") Integer petId);
    // 插入宠物图片
    int insertImage(@Param("petId") Integer petId, @Param("imageUrl") String imageUrl, @Param("isCover") Integer isCover);

    // 根据宠物ID获取封面图
    String findCoverImage(@Param("petId") Integer petId);

    // 根据宠物ID获取所有图片
    List<String> findAllImages(@Param("petId") Integer petId);

    // 删除宠物的所有图片记录
    int deleteImagesByPetId(@Param("petId") Integer petId);
}