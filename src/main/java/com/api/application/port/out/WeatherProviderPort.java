package com.api.application.port.out;

import com.api.domain.model.Coordinates;
import com.api.domain.model.WeatherInfo;
import io.smallrye.mutiny.Uni;

public interface WeatherProviderPort {

    Uni<WeatherInfo> getWeather(Coordinates coordinates);
}
