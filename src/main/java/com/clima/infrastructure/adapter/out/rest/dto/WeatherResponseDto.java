package com.clima.infrastructure.adapter.out.rest.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record WeatherResponseDto(
        CoordDto coord,
        List<WeatherConditionDto> weather,
        MainDto main,
        Integer visibility,
        WindDto wind,
        CloudsDto clouds,
        Long dt,
        SysDto sys,
        Integer timezone,
        String name
) {}
