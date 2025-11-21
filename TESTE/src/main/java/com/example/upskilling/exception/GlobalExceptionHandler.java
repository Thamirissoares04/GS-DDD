package com.example.upskilling.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus; 
import org.springframework.http.HttpStatusCode; 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import java.util.stream.Collectors;

@RestControllerAdvice 
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(RuntimeException.class) 
    public ResponseEntity<ErrorResponse> handleRuntime(RuntimeException ex){ 
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse(400,"Bad Request",ex.getMessage())); 
    }

    @Override 
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
        MethodArgumentNotValidException ex, 
        HttpHeaders headers, 
        HttpStatusCode status, 
        WebRequest request) {
            
        String msg = ex.getBindingResult().getFieldErrors().stream()
            .map(e -> e.getField() + ": " + e.getDefaultMessage())
            .collect(Collectors.joining("; "));
            
    
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse(400,"Validation Error",msg));
    }
}