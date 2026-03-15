package com.example.order.managment1.AOP;

import org.junit.Before;

public void logRequest(JoinPoint joinPoint){

    @Before("execution(* com.example.order.managment1.*.*(..))")
    System.out.println("API Called: " + joinPoint.getSignature());
}
