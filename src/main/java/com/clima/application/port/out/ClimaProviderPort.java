package com.clima.application.port.out;

import com.clima.domain.model.Coordenadas;
import com.clima.domain.model.InformacionClima;
import io.smallrye.mutiny.Uni;

public interface ClimaProviderPort {

    Uni<InformacionClima> obtenerClima(Coordenadas coordenadas);
}
