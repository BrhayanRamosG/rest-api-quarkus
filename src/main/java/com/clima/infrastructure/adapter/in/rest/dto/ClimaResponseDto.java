package com.clima.infrastructure.adapter.in.rest.dto;

import lombok.Builder;
import lombok.Value;

import java.util.List;

@Value
@Builder
public class ClimaResponseDto {

    String ciudad;
    String pais;
    CoordenadasDto coordenadas;
    TemperaturaDto temperatura;
    Integer presion;
    Integer humedad;
    Integer visibilidad;
    VientoResponseDto viento;
    Integer nubes;
    SolDto sol;
    List<CondicionResponseDto> condiciones;
}
