package com.clima.domain.model;

import java.time.Instant;
import java.util.List;

public record ClimaActual(
        Instant fechaHora,
        Instant amanecer,
        Instant atardecer,
        Double temperatura,
        Double sensacionTermica,
        Integer presion,
        Integer humedad,
        Double puntoRocio,
        Double indiceUv,
        Integer nubes,
        Integer visibilidad,
        Viento viento,
        List<CondicionClimatica> condiciones
) {}
