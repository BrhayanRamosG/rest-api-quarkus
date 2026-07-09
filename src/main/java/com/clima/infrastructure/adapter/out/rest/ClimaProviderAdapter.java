package com.clima.infrastructure.adapter.out.rest;

import com.clima.application.port.out.ClimaProviderPort;
import com.clima.domain.exception.ServicioExternoException;
import com.clima.domain.model.Coordenadas;
import com.clima.domain.model.InformacionClima;
import com.clima.infrastructure.adapter.out.rest.mapper.ClimaExternalMapper;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class ClimaProviderAdapter implements ClimaProviderPort {

    private final ClimaExternalClient client;
    private final ClimaExternalMapper mapper;
    private final String apiKey;

    public ClimaProviderAdapter(
            @RestClient ClimaExternalClient client,
            ClimaExternalMapper mapper,
            @ConfigProperty(name = "openweathermap.api-key") String apiKey) {
        this.client = client;
        this.mapper = mapper;
        this.apiKey = apiKey;
    }

    @Override
    public Uni<InformacionClima> obtenerClima(Coordenadas coordenadas) {
        return client.obtenerClima(
                        coordenadas.latitud(),
                        coordenadas.longitud(),
                        apiKey,
                        "metric",
                        "es"
                )
                .map(mapper::toDomain)
                .onFailure()
                .transform(error -> new ServicioExternoException(
                        "Error al consultar OpenWeatherMap: " + error.getMessage(), error));
    }
}
