package com.tecsup.pedidos.aspect;

import com.tecsup.pedidos.entity.AuditoriaLog;
import com.tecsup.pedidos.repository.AuditoriaLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class AuditoriaAspect {

    private final AuditoriaLogRepository auditoriaLogRepository;

    @AfterReturning("execution(* com.tecsup.pedidos.service.*.guardar(..)) || " +
            "execution(* com.tecsup.pedidos.service.*.actualizar(..)) || " +
            "execution(* com.tecsup.pedidos.service.*.eliminar(..)) || " +
            "execution(* com.tecsup.pedidos.service.PedidoService.registrar(..))")
    public void registrarAuditoria(JoinPoint joinPoint) {

        String metodo = joinPoint.getSignature().getDeclaringTypeName() + "." + joinPoint.getSignature().getName();

        String accion = obtenerAccion(joinPoint.getSignature().getName());

        String usuario = obtenerUsuarioAutenticado();

        AuditoriaLog auditoriaLog = AuditoriaLog.builder()
                .accion(accion)
                .metodo(metodo)
                .fecha(LocalDateTime.now())
                .usuario(usuario)
                .build();

        auditoriaLogRepository.save(auditoriaLog);
    }

    private String obtenerAccion(String nombreMetodo) {
        return switch (nombreMetodo) {
            case "guardar" -> "REGISTRO";
            case "actualizar" -> "ACTUALIZACIÓN";
            case "eliminar" -> "ELIMINACIÓN";
            case "registrar" -> "REGISTRO DE PEDIDO";
            default -> "OPERACIÓN";
        };
    }

    private String obtenerUsuarioAutenticado() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getName() == null) {
            return "ANÓNIMO";
        }

        return authentication.getName();
    }
}