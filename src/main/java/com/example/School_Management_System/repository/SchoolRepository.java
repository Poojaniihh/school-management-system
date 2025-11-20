package com.example.School_Management_System.repository;

import com.example.School_Management_System.modal.School;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SchoolRepository extends JpaRepository<School , Long> {

    List<School> findByEstablishedYearAfter(Integer year);
    List<School> findByStudentCapacityGreaterThan(Integer capacity);
    List<School> findByCity(String city);
    List<School> findBySchoolType(String schoolType);
    Optional<School> findByNameContainingIgnoreCase(String name);
    List<School> findByIsActiveTrue();
    @Query("SELECT s FROM School s WHERE SIZE(s.students) > :minStudents")
    List<School> findSchoolsWithMoreThanXStudents(@Param("minStudents") int
                                                          minStudents);

    @Query("SELECT s FROM School s WHERE s.currentStudentCount < s.studentCapacity")
    List<School> findSchoolsWithAvailableCapacity();
}
