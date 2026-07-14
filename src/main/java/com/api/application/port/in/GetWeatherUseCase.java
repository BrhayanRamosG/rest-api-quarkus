package com.api.application.port.in;

import com.api.domain.model.Coordinates;
import com.api.domain.model.WeatherInfo;
import io.smallrye.mutiny.Uni;

@FunctionalInterface
public interface GetWeatherUseCase {

    Uni<WeatherInfo> getByCoordinates(Coordinates coordinates);
}
