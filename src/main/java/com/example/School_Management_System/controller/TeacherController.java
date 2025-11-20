package com.example.School_Management_System.controller;

import com.example.School_Management_System.modal.Teacher;
import com.example.School_Management_System.service.SchoolService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    @Resource
    private SchoolService schoolService;

    @GetMapping("/specialization/{specialization}")
    public List<Teacher> findBySpecialization(@PathVariable String specialization) {
        return schoolService.findTeachersBySpecialization(specialization);
    }
}

