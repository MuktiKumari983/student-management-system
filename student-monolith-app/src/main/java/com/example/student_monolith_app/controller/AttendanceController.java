package com.example.student_monolith_app.controller;

import com.example.student_monolith_app.model.Attendance;
import com.example.student_monolith_app.service.AttendanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }
    @PostMapping
    public Attendance markAttendance(@RequestBody Attendance attendance){
        return attendanceService.markAttendance(attendance);
    }
    @GetMapping
    public List<Attendance> getAllAttendance(){
        return attendanceService.getAllAttendance();
    }
}
