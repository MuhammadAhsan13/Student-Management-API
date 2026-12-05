package com.student.StudentManagementAPI.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ErrorResponseDto {
    private LocalDateTime timeStamp;
    private int status;
    private String message;
    private String path;

    public ErrorResponseDto(LocalDateTime timeStamp,int status,String message,String path){
        this.timeStamp = timeStamp;
        this.status = status;
        this.message = message;
        this.path = path;
    }

}
