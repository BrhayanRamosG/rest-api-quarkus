package com.api.application.port.in;

import com.api.domain.model.Coordenadas;
import com.api.domain.model.InformacionClima;
import io.smallrye.mutiny.Uni;

public interface ConsultarClimaUseCase {

    Uni<InformacionClima> consultarPorCoordenadas(Coordenadas coordenadas);
}
