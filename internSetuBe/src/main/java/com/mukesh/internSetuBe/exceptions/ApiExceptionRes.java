package com.mukesh.internSetuBe.exceptions;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;


@Data
public class ApiExceptionRes {
    private LocalDateTime timeStamp;
    private String error;
    private HttpStatus status;

    public ApiExceptionRes(String error, HttpStatus status){
        this.error = error;
        this.status = status;
        this.timeStamp = LocalDateTime.now();
    }
}
