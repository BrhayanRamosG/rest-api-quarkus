package com.api.application.port.out;

import com.api.domain.model.Coordenadas;
import com.api.domain.model.InformacionClima;
import io.smallrye.mutiny.Uni;

public interface ClimaProviderPort {

    Uni<InformacionClima> obtenerClima(Coordenadas coordenadas);
}
