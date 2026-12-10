package com.student.StudentManagementAPI.repository;

import com.student.StudentManagementAPI.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long> {
    boolean existsByEmail(String email);
    Optional<Student> findByIdAndDeletedFalse(Long id);
    List<Student> findAllByDeletedFalse();
    List<Student> findAllByNameContainingIgnoreCaseAndDeletedFalse(String name);
    Optional<Student> findByEmailAndDeletedFalse(String email);
}
