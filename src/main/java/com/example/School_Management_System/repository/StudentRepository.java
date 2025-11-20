package com.example.School_Management_System.repository;

import com.example.School_Management_System.enums.GradeLevel;
import com.example.School_Management_System.modal.Student;
import com.example.School_Management_System.modal.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByGradeLevel(GradeLevel gradeLevel);

}
