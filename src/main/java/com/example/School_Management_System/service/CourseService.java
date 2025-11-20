package com.example.School_Management_System.service;

import com.example.School_Management_System.enums.CourseLevel;
import com.example.School_Management_System.enums.Semester;
import com.example.School_Management_System.modal.Course;
import com.example.School_Management_System.modal.Student;
import com.example.School_Management_System.repository.CourseRepository;
import com.example.School_Management_System.repository.StudentRepository;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class CourseService {

    @Resource
    private CourseRepository courseRepository;

    @Resource
    private StudentRepository studentRepository;


    // enroll single student (with capacity check)
    public String enrollStudent(Long courseId, Long studentId) {

        Course course = courseRepository.findById(courseId).orElse(null);
        Student student = studentRepository.findById(studentId).orElse(null);

        if (course == null || student == null) return "Course or student not found";

        if (course.getStudents().size() >= course.getMaxStudents()) {
            return "Course is full";
        }

        course.getStudents().add(student);
        course.setCurrentEnrollment(course.getStudents().size());
        courseRepository.save(course);

        return "Student enrolled";
    }


    // bulk enroll students
    public String bulkEnroll(Long courseId, List<Long> studentIds) {

        Course course = courseRepository.findById(courseId).orElse(null);
        if (course == null) return "Course not found";

        for (Long id : studentIds) {
            Student s = studentRepository.findById(id).orElse(null);
            if (s != null && course.getStudents().size() < course.getMaxStudents()) {
                course.getStudents().add(s);
            }
        }

        course.setCurrentEnrollment(course.getStudents().size());
        courseRepository.save(course);

        return "Bulk enrollment completed";
    }


    // drop student
    public String dropStudent(Long courseId, Long studentId) {

        Course course = courseRepository.findById(courseId).orElse(null);
        Student student = studentRepository.findById(studentId).orElse(null);

        if (course == null || student == null) return "Course or student not found";

        course.getStudents().remove(student);
        course.setCurrentEnrollment(course.getStudents().size());
        courseRepository.save(course);

        return "Student dropped";
    }


// get student's courses



    // find courses with available seats
    public List<Course> getAvailableCourses() {
        return courseRepository.findCoursesWithAvailableSlots();
    }


    // enrollment statistics
    public String getEnrollmentStats(Long courseId) {
        Course course = courseRepository.findById(courseId).orElse(null);
        if (course == null) return "Course not found";

        return "Current: " + course.getCurrentEnrollment() +
                " / Max: " + course.getMaxStudents();
    }


    // find by semester and year
    public List<Course> findBySemesterAndYear(Semester semester, Integer year) {
        return courseRepository.findBySemesterAndAcademicYear(semester, year);
    }


    // find by department
    public List<Course> findByDepartment(String department) {
        return courseRepository.findByDepartment(department);
    }


    // find by level
    public List<Course> findByLevel(CourseLevel level) {
        return courseRepository.findByLevel(level);
    }
}

