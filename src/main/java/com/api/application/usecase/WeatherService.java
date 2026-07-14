package com.api.application.usecase;

import com.api.application.port.in.GetWeatherUseCase;
import com.api.application.port.out.WeatherProviderPort;
import com.api.domain.model.Coordinates;
import com.api.domain.model.WeatherInfo;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;

@ApplicationScoped
@RequiredArgsConstructor
public class WeatherService implements GetWeatherUseCase {

    private final WeatherProviderPort weatherProvider;

    @Override
    public Uni<WeatherInfo> getByCoordinates(Coordinates coordinates) {
        return weatherProvider.getWeather(coordinates);
    }
}
