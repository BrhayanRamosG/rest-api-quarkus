package com.api.infrastructure.adapter.in.rest.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CoordenadasDto {

    Double latitud;
    Double longitud;
}
