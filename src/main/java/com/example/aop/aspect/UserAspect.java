package com.example.aop.aspect;

import com.example.aop.entity.AuditLog;
import com.example.aop.exception.InvalidUserException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class UserAspect {


    @Before("execution(* com.example.aop.service.UserService.placeOrder(..))")
    public void  checkUser(){
        String  role = "CUSTOMER";
        if(!role.equals("CUSTOMER")){
            throw new InvalidUserException("Only Customers are allowed to place order");
        }
        System.out.println("User Authentication Successful!");
    }

    @AfterReturning("execution(* com.example.aop.service.UserService.placeOrder(..))")
    public void auditLog(JoinPoint joinPoint){
        System.out.println("Log Audited!!!!");
    }


}
