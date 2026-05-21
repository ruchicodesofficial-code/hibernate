package com.jobportal.service.impl;

import com.jobportal.dao.UserSkillDao;
import com.jobportal.daoimpl.UserSkillDaoImpl;
import com.jobportal.entity.UserSkill;
import com.jobportal.service.UserSkillService;

import java.util.List;

public class UserSkillServiceImpl implements UserSkillService {

private UserSkillDao userSkillDao = new UserSkillDaoImpl();
    @Override
    public void addOrUpdateUserSkill(UserSkill userSkill) {
int userId = userSkill.getUser().getId();
List<UserSkill> existingSkills = userSkillDao.getSkillsByUser(userId);
if (existingSkills!=null&&!existingSkills.isEmpty()){
    UserSkill existing = existingSkills.get(0);
    existing.setExperienceInYears(userSkill.getExperienceInYears());
    existing.setProficiencyLevel(userSkill.getProficiencyLevel());
    userSkillDao.saveUserSkill(existing);
    return;
}
userSkillDao.saveUserSkill(userSkill);
    }

    @Override
    public List<UserSkill> getSkillByUser(int userId) {
        return userSkillDao.getSkillsByUser(userId);
    }
}