package com.example.School_Management_System.repository;

import com.example.School_Management_System.enums.CourseLevel;
import com.example.School_Management_System.enums.Semester;
import com.example.School_Management_System.modal.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Locale;

@Repository
public interface CourseRepository extends JpaRepository<Course , Long> {

    List<Course> findByMaxStudentsGreaterThan(Integer maxStudents);
    List<Course> findByIsActiveTrue();
    List<Course> findByTeacherIsNull();
    List<Course> findBySemesterAndAcademicYear(Semester semester, Integer academicYear);
    List<Course> findByDepartment(String department);
    List<Course> findByCredits(Integer credits);
    List<Course> findByLevel(CourseLevel level);

    @Query("SELECT c FROM Course c WHERE SIZE(c.students) < c.maxStudents")
    List<Course> findCoursesWithAvailableSlots();

    @Query("SELECT c FROM Course c WHERE SIZE(c.students) = 0")
    List<Course> findCoursesWithNoStudents();

    @Query("SELECT c FROM Course c WHERE c.currentEnrollment > 0")
    List<Course> findCoursesWithEnrollments();
}
