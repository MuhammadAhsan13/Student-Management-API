package com.student.StudentManagementAPI.repository;

import com.student.StudentManagementAPI.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long> {
    // Checks whether a student with the given email already exists.
    boolean existsByEmail(String email);
    // Finds a student by ID, excluding soft-deleted records.
    Optional<Student> findByIdAndDeletedFalse(Long id);
    // Retrieves all students who are not soft-deleted.
    List<Student> findAllByDeletedFalse();
    // Searches active students by name using a case-insensitive partial match.
    List<Student> findAllByNameContainingIgnoreCaseAndDeletedFalse(String name);
    // Finds an active student by email.
    Optional<Student> findByEmailAndDeletedFalse(String email);
}
