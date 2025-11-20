package com.example.School_Management_System.service;

import com.example.School_Management_System.modal.School;
import com.example.School_Management_System.modal.Student;
import com.example.School_Management_System.modal.Teacher;
import com.example.School_Management_System.repository.SchoolRepository;
import com.example.School_Management_System.repository.StudentRepository;
import com.example.School_Management_System.repository.TeacherRepository;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchoolService {

    @Resource
    private SchoolRepository schoolRepository;

    @Resource
    private StudentRepository studentRepository;

    @Resource
    private TeacherRepository teacherRepository;


    // transfer student from one school to another
    public String transferStudent(Long studentId, Long fromSchoolId, Long toSchoolId) {

        Student student = studentRepository.findById(studentId).orElse(null);
        School newSchool = schoolRepository.findById(toSchoolId).orElse(null);

        if (student == null || newSchool == null) return "Student or School not found";

        student.setSchool(newSchool);
        studentRepository.save(student);

        return "Transfer successful";
    }


    // get student count for a school
    public Integer getStudentCount(Long schoolId) {
        School school = schoolRepository.findById(schoolId).orElse(null);
        return school != null ? school.getStudents().size() : 0;
    }


    // get teacher count for a school
    public Integer getTeacherCount(Long schoolId) {
        School school = schoolRepository.findById(schoolId).orElse(null);
        return school != null ? school.getTeachers().size() : 0;
    }


    // bulk add students to school
    public String addStudentsBulk(Long schoolId, List<Student> students) {
        School school = schoolRepository.findById(schoolId).orElse(null);
        if (school == null) return "School not found";

        for (Student s : students) {
            s.setSchool(school);
            studentRepository.save(s);
        }

        return "Students added successfully";
    }


    // find schools with available capacity
    public List<School> findSchoolsWithCapacity(Integer minCapacity) {
        return schoolRepository.findByStudentCapacityGreaterThan(minCapacity);
    }


    // update school's current student count
    public String updateCurrentStudentCount(Long schoolId) {
        School school = schoolRepository.findById(schoolId).orElse(null);
        if (school == null) return "School not found";

        school.setCurrentStudentCount(school.getStudents().size());
        schoolRepository.save(school);

        return "Student count updated";
    }


    // find teachers by specialization
    public List<Teacher> findTeachersBySpecialization(String specialization) {
        return teacherRepository.findBySpecialization(specialization);
    }
}
