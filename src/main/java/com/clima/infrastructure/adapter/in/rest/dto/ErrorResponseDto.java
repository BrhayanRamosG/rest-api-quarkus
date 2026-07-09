package com.clima.infrastructure.adapter.in.rest.dto;

import lombok.Builder;
import lombok.Value;

import java.time.Instant;

@Value
@Builder
public class ErrorResponseDto {

    Integer codigo;
    String mensaje;
    Instant timestamp;
}
