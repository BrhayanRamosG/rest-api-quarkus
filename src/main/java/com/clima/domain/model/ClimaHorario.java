package com.clima.domain.model;

import java.time.Instant;
import java.util.List;

public record ClimaHorario(
        Instant fechaHora,
        Double temperatura,
        Double sensacionTermica,
        Integer presion,
        Integer humedad,
        Double puntoRocio,
        Double indiceUv,
        Integer nubes,
        Integer visibilidad,
        Viento viento,
        Double probabilidadPrecipitacion,
        List<CondicionClimatica> condiciones
) {}
