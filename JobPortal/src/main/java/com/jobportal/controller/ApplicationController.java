package com.jobportal.controller;


import com.jobportal.entity.Application;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.service.ApplicationService;
import com.jobportal.service.impl.ApplicationServiceImpl;

import java.util.Scanner;

public class ApplicationController {
    private ApplicationService applicationService = new ApplicationServiceImpl();
    private Scanner sc = new Scanner(System.in);
    //main menu for application module
    public void applicationMenu(){
        while (true){
            System.out.println("\n--------------APPLICATION MENU----------------------");
            System.out.println("1. Apply For Job");
            System.out.println("2. Exit");
            System.out.println("Enter Choice: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    applyForJob();
                    break;
                case 2:
                    System.out.println("exiting application module....");
                    return;
                default:
                    System.out.println("Invalid choice....");

            }
        }
    }
    private void   applyForJob(){
        System.out.println("enter user id: ");
        int userId= Integer.parseInt(sc.nextLine());

        System.out.println("enter job id: ");
        int jobId = Integer.parseInt(sc.nextLine());
        User user = new User();
        user.setId(userId);
        Job job = new Job();
        job.setId(jobId);

        Application application = new Application();
        application.setUser(user);
        application.setJob(job);
        application.setStatus("APPLIED");
        try{
            applicationService.applyForJob(application);
            System.out.println("Job applied successfully");
        }
        catch (Exception e){
            System.out.println("Application Failed: "+e.getMessage());
        }
    }
    }

