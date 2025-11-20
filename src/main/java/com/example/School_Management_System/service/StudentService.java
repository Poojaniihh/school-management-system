package com.example.School_Management_System.service;


import com.example.School_Management_System.enums.GradeLevel;
import com.example.School_Management_System.modal.Student;
import com.example.School_Management_System.modal.StudentProfile;
import com.example.School_Management_System.repository.StudentProfileRepository;
import com.example.School_Management_System.repository.StudentRepository;
import jakarta.annotation.Resource;
import org.hibernate.jdbc.Expectation;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Resource
    private StudentRepository studentRepository;
    private StudentProfileRepository studentProfileRepository;

    public void createStudentWithProfile(Student student , StudentProfile studentProfile){
        studentRepository.save(student);
        studentProfileRepository.save(studentProfile);
    }

    public void updateStudentProfile(Student studentDTO) {
        studentRepository.save(studentDTO);
    }

    public List<Student> getStudentWithProfile(Student student){
        return studentRepository.findAll();
    }

    public String deleteStudentAndProfile(Long id) {
        studentRepository.deleteById(id);
        return "Student Profile Deleted";
    }

    public List<Student> FindStudentsByGradeLevel(GradeLevel gradeLevel){
        return studentRepository.findByGradeLevel(gradeLevel);
    }

}
