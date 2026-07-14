package com.api.infrastructure.adapter.in.rest.mapper;

import com.api.domain.model.WeatherCondition;
import com.api.domain.model.WeatherInfo;
import com.api.infrastructure.adapter.in.rest.dto.ConditionResponseDto;
import com.api.infrastructure.adapter.in.rest.dto.CoordinatesDto;
import com.api.infrastructure.adapter.in.rest.dto.SunDto;
import com.api.infrastructure.adapter.in.rest.dto.TemperatureDto;
import com.api.infrastructure.adapter.in.rest.dto.WeatherResponseDto;
import com.api.infrastructure.adapter.in.rest.dto.WindResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "jakarta-cdi")
public interface WeatherResponseMapper {

    @Mapping(target = "city", source = "cityName")
    @Mapping(target = "coordinates", expression = "java(toCoordinatesDto(domain))")
    @Mapping(target = "temperature", expression = "java(toTemperatureDto(domain))")
    @Mapping(target = "wind", expression = "java(toWindDto(domain))")
    @Mapping(target = "sun", expression = "java(toSunDto(domain))")
    WeatherResponseDto toResponse(WeatherInfo domain);

    ConditionResponseDto toResponse(WeatherCondition domain);

    default CoordinatesDto toCoordinatesDto(WeatherInfo domain) {
        return new CoordinatesDto(domain.coordinates().latitude(), domain.coordinates().longitude());
    }

    default TemperatureDto toTemperatureDto(WeatherInfo domain) {
        return new TemperatureDto(
                domain.temperature(), domain.feelsLike(),
                domain.minTemperature(), domain.maxTemperature());
    }

    default WindResponseDto toWindDto(WeatherInfo domain) {
        return new WindResponseDto(domain.wind().speed(), domain.wind().direction(), domain.wind().gust());
    }

    default SunDto toSunDto(WeatherInfo domain) {
        return new SunDto(
                domain.sunrise() != null ? domain.sunrise().toString() : null,
                domain.sunset() != null ? domain.sunset().toString() : null
        );
    }
}
