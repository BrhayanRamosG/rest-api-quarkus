package com.api.infrastructure.adapter.in.rest;

import com.api.application.port.in.GetWeatherUseCase;
import com.api.domain.model.Coordinates;
import com.api.infrastructure.adapter.in.rest.dto.WeatherResponseDto;
import com.api.infrastructure.adapter.in.rest.mapper.WeatherResponseMapper;
import io.smallrye.mutiny.Uni;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import lombok.RequiredArgsConstructor;

@Path("/v1/weather")
@RequiredArgsConstructor
public class WeatherResource {

    private final GetWeatherUseCase getWeatherUseCase;
    private final WeatherResponseMapper responseMapper;

    @GET
    @Path("/{lat}/{lon}")
    @Produces(MediaType.APPLICATION_JSON)
    public Uni<WeatherResponseDto> getWeather(
            @PathParam("lat") @NotNull @Min(-90) @Max(90) Double lat,
            @PathParam("lon") @NotNull @Min(-180) @Max(180) Double lon) {

        return getWeatherUseCase
                .getByCoordinates(new Coordinates(lat, lon))
                .map(responseMapper::toResponse);
    }
}
