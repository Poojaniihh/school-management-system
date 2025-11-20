package com.example.School_Management_System.modal;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "student_profiles")
public class StudentProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 255)
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String country;

    @Pattern(regexp = "\\d{10}")
    private String phoneNumber;

    @NotBlank
    private String emergencyContactName;

    @Pattern(regexp = "\\d{10}")
    private String emergencyContactPhone;
    private String emergencyContactRelationship;

    @NotBlank
    private String bloodGroup;

    @NotBlank
    private String parentName;
    private String parentEmail;

    @Pattern(regexp = "\\d{10}")
    private String parentPhone;
    private String medicalConditions;
    private String allergies;
    private String medications;
    private String photoUrl;
    private String nationalId;
    private String passportNumber;

    // One-to-One relationship
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private Student student;
}
