package com.tecsup.pedidos.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.tecsup.pedidos.service.*.*(..))")
    public void logInicio(JoinPoint joinPoint) {
        System.out.println("INICIO DEL MÉTODO: " + joinPoint.getSignature().getName());
    }

    @AfterReturning("execution(* com.tecsup.pedidos.service.*.*(..))")
    public void logFin(JoinPoint joinPoint) {
        System.out.println("FIN DEL MÉTODO: " + joinPoint.getSignature().getName());
    }
}