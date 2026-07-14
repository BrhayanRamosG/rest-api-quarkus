package com.api.infrastructure.adapter.out.rest;

import com.api.infrastructure.adapter.out.rest.dto.WeatherResponseDto;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "weather-api")
@Path("/data/2.5/weather")
public interface WeatherExternalClient {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    Uni<WeatherResponseDto> getWeather(
            @QueryParam("lat") Double lat,
            @QueryParam("lon") Double lon,
            @QueryParam("appid") String apiKey,
            @QueryParam("units") String units,
            @QueryParam("lang") String lang
    );
}
