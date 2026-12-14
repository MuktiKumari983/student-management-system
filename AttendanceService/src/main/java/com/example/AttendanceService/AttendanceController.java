package com.example.AttendanceService;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final RestClient restClient = RestClient.create();

    @GetMapping("/{id}")
    public String getAttendance(@PathVariable int id) {
        String student = restClient.get()
                .uri("http://localhost:8081/students/{id}", id)
                .retrieve()
                .body(String.class);

        return student + ", Attendance: Present";
    }
}