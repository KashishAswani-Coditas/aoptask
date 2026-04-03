package com.example.aop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class AdminAspect {

    @Before("execution(* com.example.aop.service.AdminService.updateProduct(..))")
    public void checkAdmin(){
        String role = "ADMIN";
        if(!role.equals("ADMIN")){
            throw new RuntimeException("ONLY ADMIN ALLOWED");
        }
    }

    @AfterReturning("execution(* com.example.aop.service.AdminService.updateProduct(..))")
    public void auditLog(JoinPoint joinPoint){
        System.out.println("Log Audited!!!!");
    }
}
