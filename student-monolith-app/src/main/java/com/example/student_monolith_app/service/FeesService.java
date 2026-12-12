package com.example.student_monolith_app.service;

import com.example.student_monolith_app.model.Fees;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FeesService {
    private final StudentService studentService;
    private final List<Fees> payments=new ArrayList<>();

    public FeesService(StudentService studentService) {
        this.studentService = studentService;
    }
    public Fees addFeePayment(Fees fees){
        if(!studentService.studentExists(fees.getStudentId())){
            throw new IllegalArgumentException("Student not found with ID: " + fees.getStudentId());
        }
        payments.add(fees);
        return fees;
    }
    public Fees getFeeStatusByStudentId(int studentId){
        return payments.stream()
                .filter(f->f.getStudentId()==studentId)
                .findFirst()
                .orElse(null);
    }
}
