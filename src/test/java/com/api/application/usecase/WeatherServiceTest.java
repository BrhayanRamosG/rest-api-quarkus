package com.api.application.usecase;

import com.api.application.port.out.WeatherProviderPort;
import com.api.domain.model.*;
import io.smallrye.mutiny.Uni;
import io.smallrye.mutiny.helpers.test.UniAssertSubscriber;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WeatherServiceTest {

    @Mock
    private WeatherProviderPort weatherProvider;

    @InjectMocks
    private WeatherService service;

    @Test
    void getByCoordinates_shouldDelegateToProvider() {
        var coordinates = new Coordinates(14.64, -90.51);
        when(weatherProvider.getWeather(coordinates)).thenReturn(Uni.createFrom().item(createWeatherInfo()));

        service.getByCoordinates(coordinates)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted();

        verify(weatherProvider).getWeather(coordinates);
    }

    @Test
    void getByCoordinates_shouldPropagateError() {
        var coordinates = new Coordinates(14.64, -90.51);
        when(weatherProvider.getWeather(coordinates)).thenReturn(Uni.createFrom().failure(new RuntimeException("Connection error")));

        service.getByCoordinates(coordinates)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertFailedWith(RuntimeException.class, "Connection error");

        verify(weatherProvider).getWeather(coordinates);
    }

    @Test
    void getByCoordinates_shouldInvokeProviderWithCorrectCoordinates() {
        var coordinates = new Coordinates(40.41, -3.70);
        when(weatherProvider.getWeather(any())).thenReturn(Uni.createFrom().item(createWeatherInfo()));

        service.getByCoordinates(coordinates)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted();

        verify(weatherProvider).getWeather(coordinates);
        verifyNoMoreInteractions(weatherProvider);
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
