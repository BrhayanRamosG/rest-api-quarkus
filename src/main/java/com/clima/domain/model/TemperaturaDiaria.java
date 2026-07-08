package com.clima.domain.model;

public record TemperaturaDiaria(
        Double dia,
        Double minima,
        Double maxima,
        Double noche,
        Double tarde,
        Double manana
) {}
