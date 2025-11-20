package com.example.School_Management_System.modal;

import com.example.School_Management_System.enums.Gender;
import com.example.School_Management_System.enums.GradeLevel;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.util.Date;
import java.util.Set;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String studentId;

    @NotBlank
    @Size(min = 2, max = 100)
    private String firstName;

    @NotBlank
    @Size(min = 2, max = 100)
    private String lastName;

    public School getSchool() {
        return school;
    }

    public void setSchool(School school) {
        this.school = school;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Email
    @Column(unique = true)
    private String email;

    @Past
    private Date dateOfBirth;

    @Enumerated(EnumType.STRING)
    private Gender gender;
    private Date enrollmentDate;

    @Enumerated(EnumType.STRING)
    private GradeLevel gradeLevel;
    private Boolean isActive;


    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL, fetch =
            FetchType.LAZY)
    private StudentProfile profile;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "school_id")
    private School school;


}