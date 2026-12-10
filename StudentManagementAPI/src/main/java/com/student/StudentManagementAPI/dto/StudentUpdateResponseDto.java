package com.student.StudentManagementAPI.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class StudentUpdateResponseDto {
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private String department;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
