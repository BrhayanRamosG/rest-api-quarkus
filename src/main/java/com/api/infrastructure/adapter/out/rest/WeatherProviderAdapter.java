package com.api.infrastructure.adapter.out.rest;

import com.api.application.port.out.WeatherProviderPort;
import com.api.domain.exception.ExternalServiceException;
import com.api.domain.model.Coordinates;
import com.api.domain.model.WeatherInfo;
import com.api.infrastructure.adapter.out.rest.mapper.WeatherExternalMapper;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class WeatherProviderAdapter implements WeatherProviderPort {

    private final WeatherExternalClient client;
    private final WeatherExternalMapper mapper;
    private final String apiKey;

    public WeatherProviderAdapter(
            @RestClient WeatherExternalClient client,
            WeatherExternalMapper mapper,
            @ConfigProperty(name = "openweathermap.api-key") String apiKey) {
        this.client = client;
        this.mapper = mapper;
        this.apiKey = apiKey;
    }

    @Override
    public Uni<WeatherInfo> getWeather(Coordinates coordinates) {
        return client.getWeather(
                        coordinates.latitude(),
                        coordinates.longitude(),
                        apiKey,
                        "metric",
                        "es"
                )
                .map(mapper::toDomain)
                .onFailure()
                .transform(error -> new ExternalServiceException(
                        "Failed to query OpenWeatherMap: " + error.getMessage(), error));
    }
}
