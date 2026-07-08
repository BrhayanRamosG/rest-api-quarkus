package com.clima.domain.model;

import java.time.Instant;
import java.util.List;

public record ClimaDiario(
        Instant fechaHora,
        Instant amanecer,
        Instant atardecer,
        String resumen,
        TemperaturaDiaria temperatura,
        SensacionTermicaDiaria sensacionTermica,
        Integer presion,
        Integer humedad,
        Double puntoRocio,
        Viento viento,
        Integer nubes,
        Double probabilidadPrecipitacion,
        Double lluvia,
        Double nieve,
        Double indiceUv,
        List<CondicionClimatica> condiciones
) {}
