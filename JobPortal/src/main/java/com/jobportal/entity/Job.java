package com.jobportal.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false)
    private String title;

    private String description;
    private String location;
    private double salary;
    @ManyToOne
    @JoinColumn(name ="recruiter_id")
    private User recruiter;
    @OneToMany(mappedBy = "job",cascade = CascadeType.ALL)
    private List<Application> applications;
    public Job(){}

    public Job(String title, String description, String location, double salary, User recruiter, List<Application> applications) {
        this.title = title;
        this.description = description;
        this.location = location;
        this.salary = salary;
        this.recruiter = recruiter;
        this.applications = applications;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public User getRecruiter() {
        return recruiter;
    }

    public void setRecruiter(User recruiter) {
        this.recruiter = recruiter;
    }

    public List<Application> getApplications() {
        return applications;
    }

    public void setApplications(List<Application> applications) {
        this.applications = applications;
    }
}

