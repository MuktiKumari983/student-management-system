package com.example.student_api_demo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
@RestController
public class StudentController {
    @Value("${app.instance-name:Unknown}")
    private String instanceName;
   @GetMapping("/api/server")
    public String getServer(){
       return "Response From: "+instanceName;
   }
}