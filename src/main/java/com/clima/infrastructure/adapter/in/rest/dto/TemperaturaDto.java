package com.clima.infrastructure.adapter.in.rest.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class TemperaturaDto {

    Double actual;
    Double sensacionTermica;
    Double minima;
    Double maxima;
}
