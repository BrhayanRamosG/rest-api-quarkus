package com.clima.application.port.in;

import com.clima.domain.model.Coordenadas;
import com.clima.domain.model.InformacionClima;
import io.smallrye.mutiny.Uni;

public interface ConsultarClimaUseCase {

    Uni<InformacionClima> consultarPorCoordenadas(Coordenadas coordenadas);
}
