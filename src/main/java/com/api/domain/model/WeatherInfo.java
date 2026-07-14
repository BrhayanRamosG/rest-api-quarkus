package com.api.domain.model;

import java.time.Instant;
import java.util.List;

public record WeatherInfo(
        Coordinates coordinates,
        String cityName,
        String country,
        Integer timezone,
        Instant dateTime,
        Instant sunrise,
        Instant sunset,
        Double temperature,
        Double feelsLike,
        Double minTemperature,
        Double maxTemperature,
        Integer pressure,
        Integer humidity,
        Integer visibility,
        Wind wind,
        Integer clouds,
        List<WeatherCondition> conditions
) {}
