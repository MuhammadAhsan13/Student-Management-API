package com.student.StudentManagementAPI.service;

import com.student.StudentManagementAPI.dto.StudentCreateRequestDto;
import com.student.StudentManagementAPI.dto.StudentResponseDto;
import com.student.StudentManagementAPI.dto.StudentUpdateRequestDto;
import com.student.StudentManagementAPI.dto.StudentUpdateResponseDto;
import com.student.StudentManagementAPI.exception.DuplicateResourceException;
import com.student.StudentManagementAPI.exception.ResourceNotFoundException;
import com.student.StudentManagementAPI.model.Student;
import com.student.StudentManagementAPI.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public StudentResponseDto createStudent(StudentCreateRequestDto student){
        boolean email = studentRepository.existsByEmail(student.getEmail());
        if(email){
            throw new DuplicateResourceException("Student with email " + student.getEmail() + " already exist.");
        }
        Student saved = mapDtoToEntity(student);
        studentRepository.save(saved);
        return mapEntityToDto(saved);
    }
    public StudentResponseDto getStudentById(Long id){
        Student student = studentRepository.findByIdAndDeletedFalse(id).
                orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " is not exist"));
        return mapEntityToDto(student);
    }

    public void softDelete(Long id){
       Student student = studentRepository.findByIdAndDeletedFalse(id).
               orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " does not exist"));
       // mark student as deleted but actually not deleted in database.
       student.setDeleted(true);
       studentRepository.save(student);
    }
    public List<StudentResponseDto> getAllStudent(){
        List<StudentResponseDto> studentResponse = new ArrayList<>();
        List<Student> students = studentRepository.findAllByDeletedFalse();
        for(Student s : students){
            StudentResponseDto studentDTO = mapEntityToDto(s);
            studentResponse.add(studentDTO);
        }
        return studentResponse;
    }
    public StudentUpdateResponseDto updateStudent(Long id, StudentUpdateRequestDto studentRequest){
       Student student = studentRepository.findByIdAndDeletedFalse(id).
                orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " does not exist"));
       student.setName(studentRequest.getName());
       student.setDepartment(studentRequest.getDepartment());
       student.setAge(studentRequest.getAge());
       student.setUpdatedAt(LocalDateTime.now());
       studentRepository.save(student);
       return mapToDto(student);
    }
    public void deleteStudent(Long id){
       Student student = studentRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " does not exist"));
       // delete student permanently from database
       studentRepository.delete(student);
    }
    public List<StudentResponseDto> findAllByName(String name){
        return studentRepository.findAllByNameContainingIgnoreCaseAndDeletedFalse(name)
                .stream()
                .map(this::mapEntityToDto)
                .toList();
    }
    public StudentResponseDto findByEmail(String email){
        Student student = studentRepository.findByEmailAndDeletedFalse(email)
                .orElseThrow(() -> new ResourceNotFoundException("Student with email " + email+ " does not exist"));
        return mapEntityToDto(student);
    }
    // Map student -> Student Response DTO
    public StudentResponseDto mapEntityToDto(Student student){
        StudentResponseDto responseDto = new StudentResponseDto();
        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setEmail(student.getEmail());
        responseDto.setAge(student.getAge());
        responseDto.setDepartment(student.getDepartment());
        responseDto.setCreatedAt(student.getCreatedAt());

        return responseDto;
    }
    public StudentUpdateResponseDto mapToDto(Student student){
        StudentUpdateResponseDto responseDto = new StudentUpdateResponseDto();
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setDepartment(student.getDepartment());
        responseDto.setUpdatedAt(student.getUpdatedAt());
        responseDto.setId(student.getId());
        responseDto.setEmail(student.getEmail());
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
