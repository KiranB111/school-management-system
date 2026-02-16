package com.example.school_management_system.exception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Resource Not Found

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String,Object>>
    handleResourceNotFound(ResourceNotFoundException ex){

        Map<String,Object> error =
                new HashMap<>();

        error.put("timestamp", LocalDateTime.now());
        error.put("status",404);
        error.put("error","Not Found");
        error.put("message",ex.getMessage());

        return new ResponseEntity<>(
                error,
                HttpStatus.NOT_FOUND);
    }



    // Bad Request

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Map<String,Object>>
    handleBadRequest(BadRequestException ex){

        Map<String,Object> error =
                new HashMap<>();

        error.put("timestamp", LocalDateTime.now());
        error.put("status",400);
        error.put("error","Bad Request");
        error.put("message",ex.getMessage());

        return new ResponseEntity<>(
                error,
                HttpStatus.BAD_REQUEST);
    }



    // Generic Exception

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>>
    handleException(Exception ex){

        Map<String,Object> error =
                new HashMap<>();

        error.put("timestamp", LocalDateTime.now());
        error.put("status",500);
        error.put("error","Internal Server Error");
        error.put("message",ex.getMessage());

        return new ResponseEntity<>(
                error,
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
