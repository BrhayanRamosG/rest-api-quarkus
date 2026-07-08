package com.clima.domain.model;

import java.util.List;

public record InformacionClima(
        Coordenadas coordenadas,
        String zonaHoraria,
        Integer desfaseZonaHoraria,
        ClimaActual actual,
        List<ClimaHorario> horario,
        List<ClimaDiario> diario,
        List<AlertaClimatica> alertas
) {}
