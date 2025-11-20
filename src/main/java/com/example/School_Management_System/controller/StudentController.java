package com.example.School_Management_System.controller;

import com.example.School_Management_System.enums.GradeLevel;
import com.example.School_Management_System.modal.Student;
import com.example.School_Management_System.modal.StudentProfile;
import com.example.School_Management_System.service.StudentService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Resource
    private StudentService studentService;

    // create student with profile
    @PostMapping("/create")
    public String createStudentWithProfile(@RequestBody Student student,
                                           @RequestBody StudentProfile studentProfile) {
        studentService.createStudentWithProfile(student , studentProfile);
        return "Student with profile created successfully";
    }

    // update student profile
    @PutMapping("/update")
    public String updateStudentProfile(@RequestBody Student studentDTO) {
        studentService.updateStudentProfile(studentDTO);
        return "Student profile updated successfully";
    }

    // get all students with profiles
    @GetMapping("/getStudents")
    public List<Student> getAllStudentsWithProfile() {
        return studentService.getStudentWithProfile(new Student());
    }

    // delete student with profile
    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        return studentService.deleteStudentAndProfile(id);
    }

    // find students by grade level
    @GetMapping("/grade/{gradeLevel}")
    public List<Student> findStudentsByGradeLevel(@PathVariable GradeLevel gradeLevel) {
        return studentService.FindStudentsByGradeLevel(gradeLevel);
    }

}
