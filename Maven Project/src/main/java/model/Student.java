package model;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "student_data")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="student_name",length = 50,nullable = false,updatable = false)
    private String name;
    @Column(nullable = false)
    private int age;
    @OneToOne
    @JoinColumn
    private Address address;
    @ManyToMany
    @JoinTable(name="student_courses",
    joinColumns = @JoinColumn(name ="student_id"),
    inverseJoinColumns = @JoinColumn(name="course_id"))
    private List<Courses> courses;
    public Student(){}

    public List<Courses> getCourses() {
        return courses;
    }

    public void setCourses(List<Courses> courses) {
        this.courses = courses;
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
