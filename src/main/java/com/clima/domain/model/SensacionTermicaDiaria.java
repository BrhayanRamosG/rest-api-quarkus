package com.clima.domain.model;

public record SensacionTermicaDiaria(
        Double dia,
        Double noche,
        Double tarde,
        Double manana
) {}
