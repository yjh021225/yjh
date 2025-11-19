package com.happyhome.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Pet {
    private Integer petId;
    private String petName;
    private String petType;
    private String breed;
    private BigDecimal age;
    private String gender;
    private BigDecimal weight;
    private String color;
    private String healthStatus;
    private Integer isSterilized;
    private Integer isVaccinated;
    private String characterDesc;
    private Integer adoptionStatus;
    private Integer publisherId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // Getter 和 Setter
    public Integer getPetId() {
        return petId;
    }

    public void setPetId(Integer petId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public String getPetType() {
        return petType;
    }

    public void setPetType(String petType) {
        this.petType = petType;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public BigDecimal getAge() {
        return age;
    }

    public void setAge(BigDecimal age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    public void setHealthStatus(String healthStatus) {
        this.healthStatus = healthStatus;
    }

    public Integer getIsSterilized() {
        return isSterilized;
    }

    public void setIsSterilized(Integer isSterilized) {
        this.isSterilized = isSterilized;
    }

    public Integer getIsVaccinated() {
        return isVaccinated;
    }

    public void setIsVaccinated(Integer isVaccinated) {
        this.isVaccinated = isVaccinated;
    }

    public String getCharacterDesc() {
        return characterDesc;
    }

    public void setCharacterDesc(String characterDesc) {
        this.characterDesc = characterDesc;
    }

    public Integer getAdoptionStatus() {
        return adoptionStatus;
    }

    public void setAdoptionStatus(Integer adoptionStatus) {
        this.adoptionStatus = adoptionStatus;
    }

    public Integer getPublisherId() {
        return publisherId;
    }

    public void setPublisherId(Integer publisherId) {
        this.publisherId = publisherId;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
}