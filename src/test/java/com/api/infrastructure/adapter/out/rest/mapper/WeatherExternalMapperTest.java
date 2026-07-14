package com.api.infrastructure.adapter.out.rest.mapper;

import com.api.domain.model.WeatherInfo;
import com.api.infrastructure.adapter.out.rest.dto.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WeatherExternalMapperTest {

    private WeatherExternalMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(WeatherExternalMapper.class);
    }

    @Test
    void toDomain_shouldMapAllFieldsCorrectly() {
        var dto = createWeatherResponseDto();

        WeatherInfo result = mapper.toDomain(dto);

        assertNotNull(result);
        assertEquals("Guatemala City", result.cityName());
        assertEquals("GT", result.country());
        assertEquals(-21600, result.timezone());
        assertEquals(25.5, result.temperature());
        assertEquals(27.0, result.feelsLike());
        assertEquals(20.0, result.minTemperature());
        assertEquals(30.0, result.maxTemperature());
        assertEquals(1014, result.pressure());
        assertEquals(89, result.humidity());
        assertEquals(10000, result.visibility());
        assertEquals(53, result.clouds());
    }

    @Test
    void toDomain_shouldMapCoordinatesCorrectly() {
        WeatherInfo result = mapper.toDomain(createWeatherResponseDto());

        assertEquals(14.64, result.coordinates().latitude());
        assertEquals(-90.51, result.coordinates().longitude());
    }

    @Test
    void toDomain_shouldMapWindCorrectly() {
        WeatherInfo result = mapper.toDomain(createWeatherResponseDto());

        assertEquals(3.13, result.wind().speed());
        assertEquals(93, result.wind().direction());
        assertEquals(6.71, result.wind().gust());
    }

    @Test
    void toDomain_shouldConvertEpochToInstant() {
        WeatherInfo result = mapper.toDomain(createWeatherResponseDto());

        assertEquals(Instant.ofEpochSecond(1684929490L), result.dateTime());
        assertEquals(Instant.ofEpochSecond(1684926645L), result.sunrise());
        assertEquals(Instant.ofEpochSecond(1684977332L), result.sunset());
    }

    @Test
    void toDomain_shouldMapConditions() {
        WeatherInfo result = mapper.toDomain(createWeatherResponseDto());

        assertEquals(1, result.conditions().size());
        assertEquals(803, result.conditions().getFirst().id());
        assertEquals("Clouds", result.conditions().getFirst().main());
        assertEquals("broken clouds", result.conditions().getFirst().description());
        assertEquals("04d", result.conditions().getFirst().icon());
    }

    @Test
    void toInstant_shouldReturnNullForNull() {
        assertNull(mapper.toInstant(null));
    }

    @Test
    void toInstant_shouldReturnInstantForValue() {
        assertEquals(Instant.ofEpochSecond(1684929490L), mapper.toInstant(1684929490L));
    }

    private WeatherResponseDto createWeatherResponseDto() {
        return new WeatherResponseDto(
                new CoordDto(-90.51, 14.64),
                List.of(new WeatherConditionDto(803, "Clouds", "broken clouds", "04d")),
                new MainDto(25.5, 27.0, 20.0, 30.0, 1014, 89),
                10000,
                new WindDto(3.13, 93, 6.71),
                new CloudsDto(53),
                1684929490L,
                new SysDto("GT", 1684926645L, 1684977332L),
                -21600,
                "Guatemala City"
        );
    }
}
