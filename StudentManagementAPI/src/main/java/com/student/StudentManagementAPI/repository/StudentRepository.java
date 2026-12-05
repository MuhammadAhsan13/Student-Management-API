package com.student.StudentManagementAPI.repository;

import com.student.StudentManagementAPI.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
    public boolean existsByEmail(String email);
}
