package com.example.School_Management_System.controller;

import com.example.School_Management_System.modal.School;
import com.example.School_Management_System.modal.Student;
import com.example.School_Management_System.service.SchoolService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schools")
public class SchoolController {

    @Resource
    private SchoolService schoolService;


    // student count
    @GetMapping("/{id}/students/count")
    public Integer getStudentCount(@PathVariable Long id) {
        return schoolService.getStudentCount(id);
    }

    // teachers count
    @GetMapping("/{id}/teachers/count")
    public Integer getTeacherCount(@PathVariable Long id) {
        return schoolService.getTeacherCount(id);
    }

    // bulk add students
    @PostMapping("/{id}/students/bulk")
    public String addStudentsBulk(@PathVariable Long id, @RequestBody List<Student> students) {
        return schoolService.addStudentsBulk(id, students);
    }

    // transfer student
    @PutMapping("/transfer-student")
    public String transferStudent(@RequestParam Long studentId,
                                  @RequestParam Long fromSchoolId,
                                  @RequestParam Long toSchoolId) {

        return schoolService.transferStudent(studentId, fromSchoolId, toSchoolId);
    }

    // Schools with min capacity
    @GetMapping("/capacity/{minCapacity}")
    public List<School> getSchoolsByCapacity(@PathVariable Integer minCapacity) {
        return schoolService.findSchoolsWithCapacity(minCapacity);
    }

    // Schools by city
    @GetMapping("/city/{city}")
    public List<School> getSchoolsByCity(@PathVariable String city) {
        return schoolService.findSchoolsWithCapacity(Integer.valueOf(city));
    }

    // Schools by type
    @GetMapping("/type/{schoolType}")
    public List<School> getSchoolsByType(@PathVariable String schoolType) {
        return schoolService.findSchoolsWithCapacity(Integer.valueOf(schoolType));
    }
}

