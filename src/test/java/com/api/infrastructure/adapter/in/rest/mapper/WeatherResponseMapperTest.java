package com.api.infrastructure.adapter.in.rest.mapper;

import com.api.domain.model.*;
import com.api.infrastructure.adapter.in.rest.dto.WeatherResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WeatherResponseMapperTest {

    private WeatherResponseMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(WeatherResponseMapper.class);
    }

    @Test
    void toResponse_shouldMapBasicFields() {
        WeatherResponseDto result = mapper.toResponse(createWeatherInfo());

        assertEquals("Guatemala City", result.city());
        assertEquals("GT", result.country());
        assertEquals(1014, result.pressure());
        assertEquals(89, result.humidity());
        assertEquals(10000, result.visibility());
        assertEquals(53, result.clouds());
    }

    @Test
    void toResponse_shouldMapCoordinates() {
        WeatherResponseDto result = mapper.toResponse(createWeatherInfo());

        assertEquals(14.64, result.coordinates().latitude());
        assertEquals(-90.51, result.coordinates().longitude());
    }

    @Test
    void toResponse_shouldMapTemperature() {
        WeatherResponseDto result = mapper.toResponse(createWeatherInfo());

        assertEquals(25.0, result.temperature().current());
        assertEquals(27.0, result.temperature().feelsLike());
        assertEquals(20.0, result.temperature().min());
        assertEquals(30.0, result.temperature().max());
    }

    @Test
    void toResponse_shouldMapWind() {
        WeatherResponseDto result = mapper.toResponse(createWeatherInfo());

        assertEquals(3.13, result.wind().speed());
        assertEquals(93, result.wind().direction());
        assertEquals(6.71, result.wind().gust());
    }

    @Test
    void toResponse_shouldMapSunAsStrings() {
        WeatherResponseDto result = mapper.toResponse(createWeatherInfo());

        assertEquals(Instant.ofEpochSecond(1684926645L).toString(), result.sun().sunrise());
        assertEquals(Instant.ofEpochSecond(1684977332L).toString(), result.sun().sunset());
    }

    @Test
    void toResponse_shouldReturnNullSunWhenMissing() {
        var domain = new WeatherInfo(
                new Coordinates(14.64, -90.51), "City", "GT", -21600,
                Instant.now(), null, null,
                25.0, 27.0, 20.0, 30.0, 1014, 89, 10000,
                new Wind(3.0, 90, 5.0), 50, List.of()
        );

        WeatherResponseDto result = mapper.toResponse(domain);

        assertNull(result.sun().sunrise());
        assertNull(result.sun().sunset());
    }

    @Test
    void toResponse_shouldMapConditions() {
        WeatherResponseDto result = mapper.toResponse(createWeatherInfo());

        assertEquals(1, result.conditions().size());
        assertEquals(803, result.conditions().getFirst().id());
        assertEquals("Clouds", result.conditions().getFirst().main());
        assertEquals("nubes", result.conditions().getFirst().description());
        assertEquals("04d", result.conditions().getFirst().icon());
    }

    private WeatherInfo createWeatherInfo() {
        return new WeatherInfo(
                new Coordinates(14.64, -90.51),
                "Guatemala City", "GT", -21600,
                Instant.ofEpochSecond(1684929490L),
                Instant.ofEpochSecond(1684926645L),
                Instant.ofEpochSecond(1684977332L),
                25.0, 27.0, 20.0, 30.0, 1014, 89, 10000,
                new Wind(3.13, 93, 6.71), 53,
                List.of(new WeatherCondition(803, "Clouds", "nubes", "04d"))
        );
    }
}
