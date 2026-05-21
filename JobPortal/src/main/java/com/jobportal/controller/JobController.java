package com.jobportal.controller;

import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.service.JobService;
import com.jobportal.service.UserService;
import com.jobportal.service.impl.JobServiceImpl;
import com.jobportal.service.impl.UserServiceImpl;

import java.util.List;
import java.util.Scanner;

public class JobController {

    private JobService jobService = new JobServiceImpl();
    private UserService userService = new UserServiceImpl();
    private Scanner sc = new Scanner(System.in);

    // main job menu
    public void jobMenu() {

        while (true) {

            System.out.println("\n--- JOB MENU ---");
            System.out.println("1. Post Job");
            System.out.println("2. View All Jobs");
            System.out.println("3. Search Jobs");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    postJob();
                    break;

                case 2:
                    viewAllJobs();
                    break;

                case 3:
                    searchJobs();
                    break;

                case 4:
                    System.out.println("exiting job module...");
                    return;

                default:
                    System.out.println("invalid choice");
            }
        }
    }

    // post job
    private void postJob() {

        System.out.println("enter title:");
        String title = sc.nextLine();

        System.out.println("enter description:");
        String description = sc.nextLine();

        System.out.println("enter location:");
        String location = sc.nextLine();

        System.out.println("enter salary:");
        double salary = Double.parseDouble(sc.nextLine());

        System.out.println("enter recruiter id:");
        int recruiterId = Integer.parseInt(sc.nextLine());

        User recruiter = userService.getUserById(recruiterId);

        if (recruiter == null ||
                recruiter.getRole()==null||!recruiter.getRole().getName().equalsIgnoreCase("RECRUITER")) {
            System.out.println("failed to post job: Only recruiters can post jobs.");
            return;
        }

        Job job = new Job();
        job.setTitle(title);
        job.setDescription(description);
        job.setLocation(location);
        job.setSalary(salary);
        job.setRecruiter(recruiter);

        try {
            jobService.postJob(job);
            System.out.println("job posted successfully");
        } catch (Exception e) {
            System.out.println("failed to post job: " + e.getMessage());
        }
    }

    // view all jobs
    private void viewAllJobs() {

        try {
            List<Job> jobs = jobService.getAllJobs();

            System.out.println("\n--- JOB LIST ---");

            for (Job job : jobs) {
                System.out.println("ID: " + job.getId());
                System.out.println("Title: " + job.getTitle());
                System.out.println("Description: " + job.getDescription());
                System.out.println("Location: " + job.getLocation());
                System.out.println("Salary: " + job.getSalary());
                System.out.println("----------------------");
            }

        } catch (Exception e) {
            System.out.println("error fetching jobs: " + e.getMessage());
        }
    }

    // search jobs
    private void searchJobs() {

        System.out.println("enter keyword:");
        String keyword = sc.nextLine();

        try {
            List<Job> jobs = jobService.searchJobs(keyword);

            System.out.println("\n--- SEARCH RESULTS ---");

            for (Job job : jobs) {
                System.out.println(job.getTitle() + " | " + job.getLocation());
            }

        } catch (Exception e) {
            System.out.println("search failed: " + e.getMessage());
        }
    }
}