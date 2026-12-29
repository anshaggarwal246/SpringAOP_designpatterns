package com.example.SpringAOP_designpatterns.service;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
    public String createStudent(){
        System.out.println("student saved");
        return "done";
    }
}
