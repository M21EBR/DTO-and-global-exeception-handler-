package com.example.demo;

import com.example.demo.model.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<?> NotfoundException(ProductNotFoundException exception){
        ErrorResponse productnotfound = new ErrorResponse(
                        LocalDateTime.now(),
                        exception.getMessage(),
                "product not found ");
        return new ResponseEntity<>(productnotfound, HttpStatus.NOT_FOUND);
    }
}
