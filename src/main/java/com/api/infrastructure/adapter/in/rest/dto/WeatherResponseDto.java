package com.api.infrastructure.adapter.in.rest.dto;

import java.util.List;

public record WeatherResponseDto(
        String city,
        String country,
        CoordinatesDto coordinates,
        TemperatureDto temperature,
        Integer pressure,
        Integer humidity,
        Integer visibility,
        WindResponseDto wind,
        Integer clouds,
        SunDto sun,
        List<ConditionResponseDto> conditions
) {}
