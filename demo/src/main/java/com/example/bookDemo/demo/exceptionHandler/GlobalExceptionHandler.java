package com.example.bookDemo.demo.exceptionHandler;

import com.example.bookDemo.demo.exception.BookNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

@ExceptionHandler(BookNotFoundException.class)
public ResponseEntity<Object> handleBookNotFoundException(BookNotFoundException ex){
    Map<String,Object> response = new HashMap<>();
    response.put("message", ex.getMessage());
    response.put("time", LocalDateTime.now());
    return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
}
}
