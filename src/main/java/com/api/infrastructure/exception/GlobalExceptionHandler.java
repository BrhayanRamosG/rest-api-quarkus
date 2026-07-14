package com.api.infrastructure.exception;

import com.api.domain.exception.ExternalServiceException;
import com.api.infrastructure.adapter.in.rest.dto.ErrorResponseDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

import java.time.Instant;

@ApplicationScoped
public class GlobalExceptionHandler {

    @ServerExceptionMapper
    public Response handleExternalService(ExternalServiceException ex) {
        return Response.status(Response.Status.BAD_GATEWAY)
                .entity(buildError(502, "Failed to communicate with external service"))
                .build();
    }

    @ServerExceptionMapper
    public Response handleConstraintViolation(ConstraintViolationException ex) {
        String message = ex.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .reduce((a, b) -> a + "; " + b)
                .orElse("Validation error");

        return Response.status(Response.Status.BAD_REQUEST)
                .entity(buildError(400, message))
                .build();
    }

    private ErrorResponseDto buildError(Integer code, String message) {
        return new ErrorResponseDto(code, message, Instant.now());
    }
}
