package com.happyhome.service.impl;

import com.happyhome.entity.AdoptionApplication;
import com.happyhome.mapper.AdoptionApplicationMapper;
import com.happyhome.service.AdoptionApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AdoptionApplicationServiceImpl implements AdoptionApplicationService {

    @Autowired
    private AdoptionApplicationMapper applicationMapper;

    @Override
    public boolean submitApplication(AdoptionApplication application) {
        // 检查是否已经申请过
        if (hasApplied(application.getUserId(), application.getPetId())) {
            return false;
        }
        application.setApplicationStatus(0); // 设置为待审核状态
        return applicationMapper.insert(application) > 0;
    }

    @Override
    public List<Map<String, Object>> getUserApplications(Integer userId) {
        return applicationMapper.findByUserId(userId);
    }

    @Override
    public boolean hasApplied(Integer userId, Integer petId) {
        return applicationMapper.checkExist(userId, petId) > 0;
    }

    @Override
    public AdoptionApplication getApplicationById(Integer applicationId) {
        return applicationMapper.findById(applicationId);
    }

    @Override
    public List<Map<String, Object>> getAllApplications() {
        return applicationMapper.findAll();
    }

    @Override
    public boolean reviewApplication(Integer applicationId, Integer status, String comment, Integer reviewerId) {
        AdoptionApplication application = new AdoptionApplication();
        application.setApplicationId(applicationId);
        application.setApplicationStatus(status);
        application.setReviewComment(comment);
        application.setReviewerId(reviewerId);
        return applicationMapper.updateStatus(application) > 0;
    }
}