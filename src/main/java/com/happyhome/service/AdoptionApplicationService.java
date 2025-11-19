package com.happyhome.service;

import com.happyhome.entity.AdoptionApplication;
import java.util.List;
import java.util.Map;

public interface AdoptionApplicationService {

    // 提交领养申请
    boolean submitApplication(AdoptionApplication application);

    // 获取用户的申请列表
    List<Map<String, Object>> getUserApplications(Integer userId);

    // 检查是否已经申请过
    boolean hasApplied(Integer userId, Integer petId);

    // 获取申请详情
    AdoptionApplication getApplicationById(Integer applicationId);

    // 获取所有申请列表（管理员）
    List<Map<String, Object>> getAllApplications();

    // 审核申请
    boolean reviewApplication(Integer applicationId, Integer status, String comment, Integer reviewerId);
}