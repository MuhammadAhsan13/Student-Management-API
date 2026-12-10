package com.student.StudentManagementAPI.controller;

import com.student.StudentManagementAPI.dto.StudentCreateRequestDto;
import com.student.StudentManagementAPI.dto.StudentResponseDto;
import com.student.StudentManagementAPI.dto.StudentUpdateRequestDto;
import com.student.StudentManagementAPI.dto.StudentUpdateResponseDto;
import com.student.StudentManagementAPI.model.Student;
import com.student.StudentManagementAPI.service.StudentService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }
    // Creates a new student and returns HTTP 201 (CREATED).
    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@Valid @RequestBody StudentCreateRequestDto student){
        StudentResponseDto saved = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    // Retrieves a student by their unique ID.
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentByID(@PathVariable Long id){
      StudentResponseDto studentResponse = studentService.getStudentById(id);
        return ResponseEntity.ok(studentResponse);
    }
    // Soft deletes a student by marking them as deleted in the database.
    @PatchMapping("/soft-delete/{id}")
    public ResponseEntity<Void> softDelete(@PathVariable Long id){
        studentService.softDelete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    // Retrieves all active students from the database.
    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents(){
       List<StudentResponseDto> students = studentService.getAllStudent();
       return ResponseEntity.ok(students);
    }
    // Permanently deletes a student from the database by ID.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
       return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    // Updates the details of an existing student.
    @PutMapping("/{id}")
    public ResponseEntity<StudentUpdateResponseDto> updateStudent(@Valid @PathVariable Long id,
                                                                  @RequestBody StudentUpdateRequestDto studentRequest){
        StudentUpdateResponseDto responseDto = studentService.updateStudent(id,studentRequest);
        return ResponseEntity.ok().body(responseDto);
    }
    // Searches for students by name.
    @GetMapping("/search/name")
    public ResponseEntity<List<StudentResponseDto>> findAllByName(@RequestParam String name){
        List<StudentResponseDto> responseDtos = studentService.findAllByName(name);
        return ResponseEntity.ok().body(responseDtos);
    }
    // Retrieves a student by their unique email address.
    @GetMapping("/search/email")
    public ResponseEntity<StudentResponseDto> findByEmail(@RequestParam String email){
        StudentResponseDto responseDto = studentService.findByEmail(email);
        return ResponseEntity.ok().body(responseDto);
    }
}
