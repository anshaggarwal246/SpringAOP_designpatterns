package com.example.SpringAOP_designpatterns.service;

import com.example.SpringAOP_designpatterns.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    public Student createStudent(Student student){
        System.out.println("student saved");
//        return student;
        throw new RuntimeException("error occured");
    }
}
