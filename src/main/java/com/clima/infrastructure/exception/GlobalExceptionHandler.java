package com.clima.infrastructure.exception;

import com.clima.domain.exception.ServicioExternoException;
import com.clima.infrastructure.adapter.in.rest.dto.ErrorResponseDto;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

import java.time.Instant;

public class GlobalExceptionHandler {

    @ServerExceptionMapper
    public Response handleServicioExterno(ServicioExternoException ex) {
        return Response.status(Response.Status.BAD_GATEWAY)
                .entity(buildError(502, "Error al comunicarse con el servicio de clima externo"))
                .build();
    }

    @ServerExceptionMapper
    public Response handleConstraintViolation(ConstraintViolationException ex) {
        String mensaje = ex.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .reduce((a, b) -> a + "; " + b)
                .orElse("Error de validación");

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(buildError(400, mensaje))
                .build();
    }

    private ErrorResponseDto buildError(Integer codigo, String mensaje) {
        return ErrorResponseDto.builder()
                .codigo(codigo)
                .mensaje(mensaje)
                .timestamp(Instant.now())
                .build();
    }
}
