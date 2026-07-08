package com.clima.domain.model;

import java.time.Instant;
import java.util.List;

public record AlertaClimatica(
        String emisor,
        String evento,
        Instant inicio,
        Instant fin,
        String descripcion,
        List<String> etiquetas
) {}
