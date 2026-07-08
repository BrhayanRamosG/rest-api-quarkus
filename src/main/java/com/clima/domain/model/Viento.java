package com.clima.domain.model;

public record Viento(
        Double velocidad,
        Integer direccion,
        Double rafaga
) {}
