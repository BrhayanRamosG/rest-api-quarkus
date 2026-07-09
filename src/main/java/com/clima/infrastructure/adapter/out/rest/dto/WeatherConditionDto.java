package com.clima.infrastructure.adapter.out.rest.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record WeatherConditionDto(Integer id, String main, String description, String icon) {}
