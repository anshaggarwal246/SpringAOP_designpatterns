package com.example.SpringAOP_designpatterns.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Before("execution(String com.example.SpringAOP_designpatterns.service.StudentService.createStudent())")
    public void logBeforeMethod(){
        System.out.println("student will get saved");
    }
}
