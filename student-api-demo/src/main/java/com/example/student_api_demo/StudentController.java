package com.example.student_api_demo;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins="*")
public class StudentController {
   @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id){
       return new Student(id,"Mukti","Computer Science");
   }
}