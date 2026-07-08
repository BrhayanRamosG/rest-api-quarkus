package com.clima.domain.model;

import java.time.Instant;
import java.util.List;

public record InformacionClima(
        Coordenadas coordenadas,
        String nombreCiudad,
        String pais,
        Integer zonaHoraria,
        Instant fechaHora,
        Instant amanecer,
        Instant atardecer,
        Double temperatura,
        Double sensacionTermica,
        Double temperaturaMinima,
        Double temperaturaMaxima,
        Integer presion,
        Integer humedad,
        Integer visibilidad,
        Viento viento,
        Integer nubes,
        List<CondicionClimatica> condiciones
) {}
