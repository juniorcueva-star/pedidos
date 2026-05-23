package com.tecsup.pedidos.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ErrorAspect {

    @AfterThrowing(
            pointcut = "execution(* com.tecsup.pedidos.service.*.*(..))",
            throwing = "ex"
    )
    public void capturarError(JoinPoint joinPoint, Exception ex) {
        System.out.println("ERROR EN MÉTODO: " + joinPoint.getSignature().getName());
        System.out.println("MENSAJE DEL ERROR: " + ex.getMessage());
    }
}