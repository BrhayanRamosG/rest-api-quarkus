package com.api.application.usecase;

import com.api.application.port.in.ConsultarClimaUseCase;
import com.api.application.port.out.ClimaProviderPort;
import com.api.domain.model.Coordenadas;
import com.api.domain.model.InformacionClima;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ConsultarClimaUseCaseImpl implements ConsultarClimaUseCase {

    private final ClimaProviderPort climaProvider;

    public ConsultarClimaUseCaseImpl(ClimaProviderPort climaProvider) {
        this.climaProvider = climaProvider;
    }

    @Override
    public Uni<InformacionClima> consultarPorCoordenadas(Coordenadas coordenadas) {
        return climaProvider.obtenerClima(coordenadas);
    }
}
