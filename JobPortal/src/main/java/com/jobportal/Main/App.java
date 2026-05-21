package com.jobportal.Main;

import com.jobportal.controller.*;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserController userController = new UserController();
        JobController jobController = new JobController();
        ApplicationController applicationController = new ApplicationController();
        UserSkillController userSkillController = new UserSkillController();
        while (true){
            System.out.println("\n=================================================");
            System.out.println("         JOB PORTAL SYSTEM MENU    ");
            System.out.println("==================================================");
            System.out.println("1. User Module");
            System.out.println("2. Job Module");
            System.out.println("3. User Skill Module");
            System.out.println("4. Application Module");
            System.out.println("5. Exit");
            System.out.println("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    userController.userMenu();
                    break;
                case 2:
                    jobController.jobMenu();
                    break;
                case 3:
                    userSkillController.userSkillMenu();
                    break;
                case 4:
                    applicationController.applicationMenu();
                    break;
                case 5:
                    System.out.println("Exiting system....goodbye!");
                    return;
                default:
                    System.out.println("Invalid Choice.");

            }
        }
    }
}