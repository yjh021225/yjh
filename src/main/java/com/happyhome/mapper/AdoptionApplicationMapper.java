package com.happyhome.mapper;

import com.happyhome.entity.AdoptionApplication;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface AdoptionApplicationMapper {

    // 插入领养申请
    int insert(AdoptionApplication application);

    // 根据用户ID查询申请列表
    List<Map<String, Object>> findByUserId(@Param("userId") Integer userId);

    // 根据申请ID查询详情
    AdoptionApplication findById(@Param("applicationId") Integer applicationId);

    // 检查用户是否已经申请过该宠物
    int checkExist(@Param("userId") Integer userId, @Param("petId") Integer petId);

    // 更新申请状态
    int updateStatus(AdoptionApplication application);

    // 查询所有申请（管理员用）
    List<Map<String, Object>> findAll();

    // 根据宠物ID删除所有相关申请
    int deleteByPetId(@Param("petId") Integer petId);
}