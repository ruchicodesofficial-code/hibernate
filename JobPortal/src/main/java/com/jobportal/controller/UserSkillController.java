package com.jobportal.controller;


import com.jobportal.entity.User;
import com.jobportal.entity.UserSkill;
import com.jobportal.service.UserSkillService;
import com.jobportal.service.impl.UserSkillServiceImpl;

import java.util.List;
import java.util.Scanner;

public class UserSkillController {
    private UserSkillService userSkillService = new UserSkillServiceImpl();
    private Scanner sc = new Scanner(System.in);
    public void userSkillMenu(){
        while (true){
            System.out.println("\n---------USER SKILL MODULE--------");
            System.out.println("1. Add / Update skill");
            System.out.println("2. View Skill by User");
            System.out.println("3. Exit");
            System.out.println("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    addOrUpdateSkill();
                    break;
                case 2:
                    viewSKillsByUser();
                    break;
                case 3:
                    System.out.println("Exiting User Skill Module.....");
                    return;
                default:
                    System.out.println("Invalid Choice.");

            }        }
    }
    private void addOrUpdateSkill(){
        System.out.println("Enter user Id: ");
        int userId = Integer.parseInt(sc.nextLine());

        System.out.println("Enter experience in years: ");
        int exp = Integer.parseInt(sc.nextLine());

        System.out.println("Enter proficiency Level(Beginner / Intermediate / Expert): ");
        String level = sc.nextLine();
        User user = new User();
        user.setId(userId);

        UserSkill userSkill = new UserSkill();
        userSkill.setUser(user);
        userSkill.setExperienceInYears(exp);
        userSkill.setProficiencyLevel(level);
        try{
            userSkillService.addOrUpdateUserSkill(userSkill);
            System.out.println("Skill added/updates successfully!!");
        } catch (Exception e) {
            System.out.println("Operation failed: "+e.getMessage());
        }
    }
    private void viewSKillsByUser(){
        System.out.println("Enter user Id:");
        int userId = Integer.parseInt(sc.nextLine());

        try{
            List<UserSkill> skills = userSkillService.getSkillByUser(userId);
            System.out.println("\n-----USER SKILL DETAILS------");
            for(UserSkill us:skills){
                System.out.println("Experience: "+us.getExperienceInYears());
                System.out.println("Proficiency: "+us.getProficiencyLevel());
                System.out.println("---------------------------------");
            }

        }catch (Exception e){
            System.out.println("Error Fetching skills: "+e.getMessage());
        }
    }
}