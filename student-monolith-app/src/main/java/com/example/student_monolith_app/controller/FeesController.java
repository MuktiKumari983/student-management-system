package com.example.student_monolith_app.controller;

import com.example.student_monolith_app.model.Fees;
import com.example.student_monolith_app.service.FeesService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fees")
public class FeesController {
    private final FeesService feesService;

    public FeesController(FeesService feesService) {
        this.feesService = feesService;
    }

    @PostMapping
    public Fees addFeePayment(@RequestBody Fees fees) {
        return feesService.addFeePayment(fees);
    }

    @GetMapping("/{studentId}")
    public Fees getFeeStatus(@PathVariable int studentId) {
        return feesService.getFeeStatusByStudentId(studentId);
    }
}