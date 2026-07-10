package com.api.infrastructure.adapter.in.rest.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class VientoResponseDto {

    Double velocidad;
    Integer direccion;
    Double rafaga;
}
