package com.example.student_monolith_app.service;

import com.example.student_monolith_app.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
   private final List<Student> students=new ArrayList<>();
   public Student addStudent(Student student){
       students.add(student);
       return student;
   }
   public List<Student> getAllStudents(){
       return students;
   }
    public Student getStudentById(int id){
       return students.stream()
               .filter(s->s.getId()==id)
               .findFirst()
               .orElse(null);
    }
    public boolean studentExists(int id){
       return getStudentById(id)!=null;
    }
}
