package com.api.infrastructure.adapter.out.rest.mapper;

import com.api.domain.model.Coordinates;
import com.api.domain.model.WeatherCondition;
import com.api.domain.model.WeatherInfo;
import com.api.domain.model.Wind;
import com.api.infrastructure.adapter.out.rest.dto.WeatherConditionDto;
import com.api.infrastructure.adapter.out.rest.dto.WeatherResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.Instant;

@Mapper(componentModel = "jakarta-cdi")
public interface WeatherExternalMapper {

    @Mapping(target = "coordinates", expression = "java(toCoordinates(dto))")
    @Mapping(target = "cityName", source = "name")
    @Mapping(target = "country", source = "sys.country")
    @Mapping(target = "dateTime", expression = "java(toInstant(dto.dt()))")
    @Mapping(target = "sunrise", expression = "java(toInstant(dto.sys().sunrise()))")
    @Mapping(target = "sunset", expression = "java(toInstant(dto.sys().sunset()))")
    @Mapping(target = "temperature", source = "main.temp")
    @Mapping(target = "feelsLike", source = "main.feelsLike")
    @Mapping(target = "minTemperature", source = "main.tempMin")
    @Mapping(target = "maxTemperature", source = "main.tempMax")
    @Mapping(target = "pressure", source = "main.pressure")
    @Mapping(target = "humidity", source = "main.humidity")
    @Mapping(target = "wind", expression = "java(toWind(dto))")
    @Mapping(target = "clouds", source = "clouds.all")
    @Mapping(target = "conditions", source = "weather")
    WeatherInfo toDomain(WeatherResponseDto dto);

    WeatherCondition toDomain(WeatherConditionDto dto);

    default Instant toInstant(Long epoch) {
        return epoch != null ? Instant.ofEpochSecond(epoch) : null;
    }

    default Coordinates toCoordinates(WeatherResponseDto dto) {
        return new Coordinates(dto.coord().lat(), dto.coord().lon());
    }

    default Wind toWind(WeatherResponseDto dto) {
        return new Wind(dto.wind().speed(), dto.wind().deg(), dto.wind().gust());
    }
}
