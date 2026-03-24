package com.vathsav.skill9.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.vathsav.skill9.model.Student;
import com.vathsav.skill9.exception.*;

@RestController
public class StudentController {

private List<Student> students = Arrays.asList(
new Student(1,"Vathsav","CSE"),
new Student(2,"Rahul","ECE")
);

@GetMapping("/student/{id}")
public Student getStudent(@PathVariable String id){

int studentId;
try{
studentId=Integer.parseInt(id);
}catch(Exception e){
throw new InvalidInputException("Invalid ID format. Must be a number.");
}

return students.stream()
.filter(s->s.getId()==studentId)
.findFirst()
.orElseThrow(()->new StudentNotFoundException("Student not found with ID: "+studentId));
}
}