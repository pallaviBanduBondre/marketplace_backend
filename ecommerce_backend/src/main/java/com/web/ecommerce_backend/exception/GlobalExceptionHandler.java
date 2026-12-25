package com.web.ecommerce_backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.*;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<Map<String,String>> handleEmailAlreadyExists(EmailAlreadyExistsException exception){

        Map<String,String> response = Map.of("message", exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handeValidationException(MethodArgumentNotValidException exception){

       String errorMessage = exception.getBindingResult()
               .getFieldErrors()
               .stream()
               .map(error -> error.getDefaultMessage())
               .findFirst()
               .orElse("Invalid request");

       return ResponseEntity.status(HttpStatus.BAD_REQUEST)
               .body(Map.of("message",errorMessage));

    }
}
