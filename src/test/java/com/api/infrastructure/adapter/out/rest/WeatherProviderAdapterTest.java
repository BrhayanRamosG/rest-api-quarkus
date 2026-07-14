package com.api.infrastructure.adapter.out.rest;

import com.api.domain.exception.ExternalServiceException;
import com.api.domain.model.Coordinates;
import com.api.domain.model.WeatherCondition;
import com.api.domain.model.WeatherInfo;
import com.api.domain.model.Wind;
import com.api.infrastructure.adapter.out.rest.dto.CloudsDto;
import com.api.infrastructure.adapter.out.rest.dto.CoordDto;
import com.api.infrastructure.adapter.out.rest.dto.MainDto;
import com.api.infrastructure.adapter.out.rest.dto.SysDto;
import com.api.infrastructure.adapter.out.rest.dto.WeatherConditionDto;
import com.api.infrastructure.adapter.out.rest.dto.WeatherResponseDto;
import com.api.infrastructure.adapter.out.rest.dto.WindDto;
import com.api.infrastructure.adapter.out.rest.mapper.WeatherExternalMapper;
import io.smallrye.mutiny.Uni;
import io.smallrye.mutiny.helpers.test.UniAssertSubscriber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WeatherProviderAdapterTest {

    @Mock
    private WeatherExternalClient client;

    @Mock
    private WeatherExternalMapper mapper;

    private WeatherProviderAdapter adapter;

    private static final String API_KEY = "test-key";

    @BeforeEach
    void setUp() {
        adapter = new WeatherProviderAdapter(client, mapper, API_KEY);
    }

    @Test
    void getWeather_shouldCallClientWithCorrectParams() {
        var coordinates = new Coordinates(14.64, -90.51);
        var responseDto = createWeatherResponseDto();
        var weatherInfo = createWeatherInfo();

        when(client.getWeather(14.64, -90.51, API_KEY, "metric", "es"))
                .thenReturn(Uni.createFrom().item(responseDto));
        when(mapper.toDomain(responseDto)).thenReturn(weatherInfo);

        var result = adapter.getWeather(coordinates)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted()
                .getItem();

        assertNotNull(result);
        assertEquals("Guatemala City", result.cityName());
        verify(client).getWeather(14.64, -90.51, API_KEY, "metric", "es");
        verify(mapper).toDomain(responseDto);
    }

    @Test
    void getWeather_whenClientFails_shouldWrapInExternalServiceException() {
        var coordinates = new Coordinates(14.64, -90.51);

        when(client.getWeather(eq(14.64), eq(-90.51), eq(API_KEY), eq("metric"), eq("es")))
                .thenReturn(Uni.createFrom().failure(new RuntimeException("Connection timeout")));

        adapter.getWeather(coordinates)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertFailedWith(ExternalServiceException.class, "Failed to query OpenWeatherMap");
    }

    @Test
    void getWeather_shouldUseMetricUnitsAndSpanishLang() {
        var coordinates = new Coordinates(40.41, -3.70);
        var responseDto = createWeatherResponseDto();
        var weatherInfo = createWeatherInfo();

        when(client.getWeather(40.41, -3.70, API_KEY, "metric", "es"))
                .thenReturn(Uni.createFrom().item(responseDto));
        when(mapper.toDomain(responseDto)).thenReturn(weatherInfo);

        adapter.getWeather(coordinates)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted();

        verify(client).getWeather(40.41, -3.70, API_KEY, "metric", "es");
    }

    private WeatherResponseDto createWeatherResponseDto() {
        return new WeatherResponseDto(
                new CoordDto(-90.51, 14.64),
                List.of(new WeatherConditionDto(803, "Clouds", "nubes", "04d")),
                new MainDto(25.0, 27.0, 20.0, 30.0, 1014, 89),
                10000,
                new WindDto(3.13, 93, 6.71),
                new CloudsDto(53),
                1684929490L,
                new SysDto("GT", 1684926645L, 1684977332L),
                -21600,
                "Guatemala City"
        );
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
