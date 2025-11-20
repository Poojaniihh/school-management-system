package com.example.School_Management_System.repository;

import com.example.School_Management_System.enums.GradeLevel;
import com.example.School_Management_System.modal.Student;
import com.example.School_Management_System.modal.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentProfileRepository extends JpaRepository<StudentProfile , Long> {
    Optional<StudentProfile> findByStudentId(Long studentId);
    List<StudentProfile> findByBloodGroup(String bloodGroup);
    List<StudentProfile> findByEmergencyContactPhone(String phone);
    List<StudentProfile> findByCity(String city);
    List<StudentProfile> findByParentNameContainingIgnoreCase(String parentName);


}
