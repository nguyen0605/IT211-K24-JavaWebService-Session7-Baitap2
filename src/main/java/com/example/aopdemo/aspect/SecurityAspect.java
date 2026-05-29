package com.example.aopdemo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private final String currentUserRole = "VIP";

    @Before("execution(* com.example.aopdemo.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        if (!"ADMIN".equals(currentUserRole)) {
            String methodName = joinPoint.getSignature().getName();
            throw new RuntimeException("TRUY CAP BI TU CHOI: User khong co quyen goi " + methodName);
        }
    }
}
