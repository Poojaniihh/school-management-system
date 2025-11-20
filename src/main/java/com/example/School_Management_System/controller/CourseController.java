package com.example.School_Management_System.controller;

import com.example.School_Management_System.enums.CourseLevel;
import com.example.School_Management_System.enums.Semester;
import com.example.School_Management_System.modal.Course;
import com.example.School_Management_System.service.CourseService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Resource
    private CourseService courseService;


    // enroll student
    @PostMapping("/{courseId}/enroll/{studentId}")
    public String enrollStudent(@PathVariable Long courseId, @PathVariable Long studentId) {
        return courseService.enrollStudent(courseId, studentId);
    }


    // bulk enroll
    @PostMapping("/{courseId}/enroll/bulk")
    public String bulkEnroll(@PathVariable Long courseId, @RequestBody List<Long> studentIds) {
        return courseService.bulkEnroll(courseId, studentIds);
    }


    // drop student
    @DeleteMapping("/{courseId}/students/{studentId}")
    public String dropStudent(@PathVariable Long courseId, @PathVariable Long studentId) {
        return courseService.dropStudent(courseId, studentId);
    }


    // available courses
    @GetMapping("/available")
    public List<Course> getAvailableCourses() {
        return courseService.getAvailableCourses();
    }


    // enrollment statistics
    @GetMapping("/{courseId}/enrollment-stats")
    public String enrollmentStats(@PathVariable Long courseId) {
        return courseService.getEnrollmentStats(courseId);
    }


    // courses by semester and year
    @GetMapping("/semester/{semester}/year/{year}")
    public List<Course> coursesBySemesterAndYear(@PathVariable Semester semester,
                                                 @PathVariable Integer year) {

        return courseService.findBySemesterAndYear(semester, year);
    }


    // courses by department
    @GetMapping("/department/{department}")
    public List<Course> coursesByDepartment(@PathVariable String department) {
        return courseService.findByDepartment(department);
    }


    // courses by level
    @GetMapping("/level/{level}")
    public List<Course> coursesByLevel(@PathVariable CourseLevel level) {
        return courseService.findByLevel(level);
    }
}

