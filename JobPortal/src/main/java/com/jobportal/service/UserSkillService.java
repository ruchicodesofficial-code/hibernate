package com.jobportal.service;

import com.jobportal.entity.UserSkill;

import java.util.List;

public interface UserSkillService {
    void addOrUpdateUserSkill(UserSkill userSkill);
    List<UserSkill> getSkillByUser(int userId);
}
