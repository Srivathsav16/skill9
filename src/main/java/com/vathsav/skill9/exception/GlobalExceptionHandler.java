package com.vathsav.skill9.exception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;

@ControllerAdvice
public class GlobalExceptionHandler {

@ExceptionHandler(StudentNotFoundException.class)
public ResponseEntity<?> handleNotFound(StudentNotFoundException ex){
Map<String,Object> error=new HashMap<>();
error.put("timestamp",LocalDateTime.now());
error.put("message",ex.getMessage());
error.put("statusCode",404);
return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
}

@ExceptionHandler(InvalidInputException.class)
public ResponseEntity<?> handleInvalid(InvalidInputException ex){
Map<String,Object> error=new HashMap<>();
error.put("timestamp",LocalDateTime.now());
error.put("message",ex.getMessage());
error.put("statusCode",400);
return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
}

@ExceptionHandler(Exception.class)
public ResponseEntity<?> handleGeneral(Exception ex){
Map<String,Object> error=new HashMap<>();
error.put("timestamp",LocalDateTime.now());
error.put("message","Something went wrong");
error.put("statusCode",500);
return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
}
}