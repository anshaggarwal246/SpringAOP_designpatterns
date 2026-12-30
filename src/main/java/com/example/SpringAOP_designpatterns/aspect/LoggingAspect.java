package com.example.SpringAOP_designpatterns.aspect;

import com.example.SpringAOP_designpatterns.dto.Student;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Before("execution(String com.example.SpringAOP_designpatterns.service.StudentService.createStudent())")
    public void logBeforeMethod(JoinPoint joinPoint){

        //we cant modify the srgs here but we can do in AOURND
        Object[] arr = joinPoint.getArgs();
        System.out.println("student will get saved");
    }

    //in case of exception it will not be called
    @AfterReturning(
            value = "execution(* com.example.SpringAOP_designpatterns.service.StudentService.createStudent(..))",
            returning = "result")
    public void logAfterReturningMethod(JoinPoint joinPoint, Student result){
        System.out.println("After retruning called with output +" + result);

        //obj got modified cuz it was mutable and strings aret
        result.setName("temp");
        result.setAge(1000);
    }
    
} 
