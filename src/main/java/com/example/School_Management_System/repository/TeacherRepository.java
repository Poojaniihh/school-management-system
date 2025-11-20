package com.example.School_Management_System.repository;

import com.example.School_Management_System.modal.School;
import com.example.School_Management_System.modal.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher , Long> {
    List<Teacher>  findBySpecialization(String specialization);
}
