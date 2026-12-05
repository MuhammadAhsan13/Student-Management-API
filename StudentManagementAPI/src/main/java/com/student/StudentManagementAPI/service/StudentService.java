package com.student.StudentManagementAPI.service;

import com.student.StudentManagementAPI.dto.StudentCreateRequestDto;
import com.student.StudentManagementAPI.dto.StudentCreateResponseDto;
import com.student.StudentManagementAPI.exception.DuplicateResourceException;
import com.student.StudentManagementAPI.model.Student;
import com.student.StudentManagementAPI.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class StudentService {
    private StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public StudentCreateResponseDto createStudent(StudentCreateRequestDto student){
        boolean email = studentRepository.existsByEmail(student.getEmail());
        if(email){
            throw new DuplicateResourceException("Student with email " + student.getEmail() + " already exist.");
        }
        Student saved = mapDtoToEntity(student);
        studentRepository.save(saved);
        StudentCreateResponseDto responseDto = mapEntityToDto(saved);
        return responseDto;
    }
    // Map student -> Student Response DTO
    public StudentCreateResponseDto mapEntityToDto(Student student){
        StudentCreateResponseDto responseDto = new StudentCreateResponseDto();
        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setEmail(student.getEmail());
        responseDto.setAge(student.getAge());
        responseDto.setDepartment(student.getDepartment());
        responseDto.setCreatedAt(student.getCreatedAt());

        return responseDto;
    }

    public Student mapDtoToEntity(StudentCreateRequestDto requestDto){
        Student student = new Student();
        student.setName(requestDto.getName());
        student.setEmail(requestDto.getEmail());
        student.setDepartment(requestDto.getDepartment());
        student.setAge(requestDto.getAge());
        student.setDeleted(false);
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        return student;
    }
}
