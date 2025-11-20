package com.example.School_Management_System.modal;

import com.example.School_Management_System.enums.EmploymentType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "teachers")
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String teacherId;

    @NotBlank
    @Size(min = 2, max = 100)
    private String firstName;

    @NotBlank
    @Size(min = 2, max = 100)
    private String lastName;

    @Email
    @Column(unique = true)
    private String email;

    @Pattern(regexp = "\\d{10}")
    private String phone;

    @NotBlank
    private String specialization;
    private String qualification;
    private Integer yearsOfExperience;
    private Double salary;

    @Enumerated(EnumType.STRING)
    private EmploymentType employmentType;
    private Date dateOfBirth;
    private Date joinDate;
    private Date leaveDate;
    private Boolean isActive;
    private String officeRoom;
    private String officeHours;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_id")
    private School school;

    @OneToMany(mappedBy = "teacher", cascade = CascadeType.ALL, fetch =
            FetchType.LAZY)
    private List<Course> courses = new ArrayList<>();
}
