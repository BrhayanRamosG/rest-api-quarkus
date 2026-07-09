package com.clima.infrastructure.adapter.out.rest.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Value
@Builder
@Jacksonized
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherResponseDto {

    CoordDto coord;
    List<WeatherConditionDto> weather;
    MainDto main;
    Integer visibility;
    WindDto wind;
    CloudsDto clouds;
    Long dt;
    SysDto sys;
    Integer timezone;
    String name;
}
