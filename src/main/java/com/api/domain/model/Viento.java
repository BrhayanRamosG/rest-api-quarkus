package com.api.domain.model;

public record Viento(
        Double velocidad,
        Integer direccion,
        Double rafaga
) {}
