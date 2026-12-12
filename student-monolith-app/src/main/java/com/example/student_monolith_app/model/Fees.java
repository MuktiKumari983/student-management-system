package com.example.student_monolith_app.model;

public class Fees {
    private int studentId;
    private double amountPaid;
    private String status;

    public Fees() {
    }

    public Fees(int studentId, double amountPaid, String status) {
        this.studentId = studentId;
        this.amountPaid = amountPaid;
        this.status = status;
    }

    public int getStudentId() {
        return studentId;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public String getStatus() {
        return status;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
