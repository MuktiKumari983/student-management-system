package com.example.student_monolith_app.service;

import com.example.student_monolith_app.model.Attendance;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AttendanceService {
    private final StudentService studentService;
    private final List<Attendance> records=new ArrayList<>();

    public AttendanceService(StudentService studentService) {
        this.studentService = studentService;
    }
    public Attendance markAttendance(Attendance attendance){
        if(!studentService.studentExists(attendance.getStudentId())){
            throw new IllegalArgumentException("Student not found with ID: " + attendance.getStudentId());
        }
        records.add(attendance);
        return  attendance;
    }
    public List<Attendance> getAllAttendance(){
        return records;
    }
}
