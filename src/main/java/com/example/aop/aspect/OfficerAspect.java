package com.example.aop.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class OfficerAspect {
    @Before("execution(* com.example.aop.controller.OfficerController.getLogs(..))")
    public void checkAdmin(){
        String role = "OFFICER";
        if(!role.equals("OFFICER")){
            throw new RuntimeException("ONLY OFFICER ALLOWED");
        }
    }
}
