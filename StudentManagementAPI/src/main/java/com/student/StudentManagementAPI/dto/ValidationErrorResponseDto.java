package com.student.StudentManagementAPI.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
public class ValidationErrorResponseDto {
    private LocalDateTime timeStamp;
    private int status;
    private String message;
    private String path;
    private Map<String,String> fieldErrors;

    public ValidationErrorResponseDto(LocalDateTime timeStamp,int status,
                                      String message, String path, Map<String,String> fieldErrors){
        this.timeStamp = timeStamp;
        this.status = status;
        this.message = message;
        this.path = path;
        this.fieldErrors = fieldErrors;
    }
}
