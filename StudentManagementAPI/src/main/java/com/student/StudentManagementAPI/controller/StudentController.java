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
    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@Valid @RequestBody StudentCreateRequestDto student){
        StudentResponseDto saved = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentByID(@PathVariable Long id){
      StudentResponseDto studentResponse = studentService.getStudentById(id);
        return ResponseEntity.ok(studentResponse);
    }
    @PatchMapping("/soft-delete/{id}")
    public ResponseEntity<Void> softDelete(@PathVariable Long id){
        studentService.softDelete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents(){
       List<StudentResponseDto> students = studentService.getAllStudent();
       return ResponseEntity.ok(students);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
       return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<StudentUpdateResponseDto> updateStudent(@PathVariable Long id,
                                                                  @RequestBody StudentUpdateRequestDto studentRequest){
        StudentUpdateResponseDto responseDto = studentService.updateStudent(id,studentRequest);
        return ResponseEntity.ok().body(responseDto);
    }
    @GetMapping("/search/name")
    public ResponseEntity<List<StudentResponseDto>> findAllByName(@RequestParam String name){
        List<StudentResponseDto> responseDtos = studentService.findAllByName(name);
        return ResponseEntity.ok().body(responseDtos);
    }
    @GetMapping("/search/email")
    public ResponseEntity<StudentResponseDto> findByEmail(@RequestParam String email){
        StudentResponseDto responseDto = studentService.findByEmail(email);
        return ResponseEntity.ok().body(responseDto);
    }
}
