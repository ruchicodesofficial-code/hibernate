package com.jobportal.controller;

import com.jobportal.dao.RoleDao;
import com.jobportal.daoimpl.RoleDaoImpl;
import com.jobportal.entity.Role;
import com.jobportal.entity.User;
import com.jobportal.service.UserService;
import com.jobportal.service.impl.UserServiceImpl;

import java.util.Scanner;

public class UserController {

    private UserService userService = new UserServiceImpl();
    private Scanner sc = new Scanner(System.in);
    private RoleDao roleDao = new RoleDaoImpl();
    // start user module (main entry for user related flow)
    public void userMenu() {

        while (true) {

            System.out.println("\n--- USER MENU ---");
            System.out.println("1. Register User");
            System.out.println("2. Login User");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    registerUser();
                    break;

                case 2:
                    loginUser();
                    break;

                case 3:
                    System.out.println("exiting user module...");
                    return;

                default:
                    System.out.println("invalid choice");
            }
        }
    }

    // register user flow
    private void registerUser() {
        System.out.println("Select Role:");
        System.out.println("1. Recruiter");
        System.out.println("2. Candidate");
        int roleChoice = Integer.parseInt(sc.nextLine());

        System.out.println("enter name:");
        String name = sc.nextLine();

        System.out.println("enter email:");
        String email = sc.nextLine();

        System.out.println("enter password:");
        String password = sc.nextLine();

        String roleName = (roleChoice == 1) ? "RECRUITER" : "CANDIDATE";
        Role role = roleDao.getRoleByName(roleName);
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(role);

        try {
            User savedUser =userService.registerUser(user);
            if (roleName.equalsIgnoreCase("RECRUITER")) {
                System.out.println("RECRUITER REGISTERED SUCCESSFULLY");
                System.out.println("Your Recruiter ID: " + savedUser.getId());
                System.out.println("==============================\n");
            }else {
                System.out.println("candidate registered successfully");
            }


        } catch (Exception e) {
            System.out.println("registration failed: " + e.getMessage());
        }
    }

    // login user flow
    private void loginUser() {

        System.out.println("enter email:");
        String email = sc.nextLine();

        System.out.println("enter password:");
        String password = sc.nextLine();

        try {
            User user = userService.loginUser(email, password);
            System.out.println("login successful");
            System.out.println("welcome " + user.getName());
        } catch (Exception e) {
            System.out.println("login failed: " + e.getMessage());
        }
    }
}