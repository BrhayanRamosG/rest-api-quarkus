package com.clima.application.usecase;

import com.clima.application.port.in.ConsultarClimaUseCase;
import com.clima.application.port.out.ClimaProviderPort;
import com.clima.domain.model.Coordenadas;
import com.clima.domain.model.InformacionClima;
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
