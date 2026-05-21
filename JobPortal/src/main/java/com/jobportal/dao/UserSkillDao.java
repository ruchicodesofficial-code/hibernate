package com.jobportal.dao;

import com.jobportal.entity.UserSkill;

import java.util.List;

public interface UserSkillDao {
    void saveUserSkill(UserSkill userSkill);
    List<UserSkill> getSkillsByUser(int userId);
}
