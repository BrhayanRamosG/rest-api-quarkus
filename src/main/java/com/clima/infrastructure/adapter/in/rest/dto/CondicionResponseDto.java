package com.clima.infrastructure.adapter.in.rest.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CondicionResponseDto {

    Integer id;
    String principal;
    String descripcion;
    String icono;
}
