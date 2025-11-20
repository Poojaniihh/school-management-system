package com.example.School_Management_System.modal;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "schools")
public class School {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 2, max = 200)
    private String name;

    @Column(unique = true, nullable = false)
    private String code;

    @NotBlank
    @Size(max = 500)
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String country;

    @Pattern(regexp = "\\d{10}")
    private String phone;

    @Email
    private String email;
    private String website;
    private String principalName;
    private Integer establishedYear;
    private Integer studentCapacity;
    private Integer currentStudentCount;
    private Integer teacherCapacity;
    private String schoolType;
    private String accreditation;
    private String motto;
    private String missionStatement;
    private Boolean isActive;
    private Date registrationDate;

    public Integer getCurrentStudentCount() {
        return currentStudentCount;
    }

    public void setCurrentStudentCount(Integer currentStudentCount) {
        this.currentStudentCount = currentStudentCount;
    }

    public List<Teacher> getTeachers() {
        return teachers;
    }

    public void setTeachers(List<Teacher> teachers) {
        this.teachers = teachers;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    // One-to-Many relationships
    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, fetch =
            FetchType.LAZY)
    private List<Student> students = new ArrayList<>();

    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, fetch =
            FetchType.LAZY)
    private List<Teacher> teachers = new ArrayList<>();

    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL, fetch =
            FetchType.LAZY)
    private List<Course> courses = new ArrayList<>();


}
