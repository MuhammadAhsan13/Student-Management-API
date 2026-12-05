package com.student.StudentManagementAPI.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class StudentCreateRequestDto {
    @NotBlank(message = "Name cannot be null,empty or spaces")
    @Size(min = 3, max = 50 , message = "Name must be within 3 to 50 characters long")
    private String name;

    @Email(message = "Make sure email is in correct format")
    @NotBlank(message = "Email cannot be null,empty or spaces")
    private String email;

    @NotBlank(message = "Department cannot be null,empty or spaces")
    private String department;

    @NotNull(message = "Age cannot be null")
    @Positive
    @Min(value = 18 ,message = "Minimun 18 age is required")
    private Integer age;
}
