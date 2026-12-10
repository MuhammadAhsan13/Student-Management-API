package com.student.StudentManagementAPI.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentUpdateRequestDto {
    @NotBlank(message = "Name cannot be null,empty or spaces")
    @Size(min = 3, max = 50 , message = "Name must be within 3 to 50 characters long")
    private String name;


    @NotBlank(message = "Department cannot be null,empty or spaces")
    private String department;

    @NotNull(message = "Age cannot be null")
    @Positive
    @Min(value = 18 ,message = "Minimum 18 age is required")
    private Integer age;
}
