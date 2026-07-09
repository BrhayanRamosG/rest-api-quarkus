package com.clima.infrastructure.adapter.out.rest;

import com.clima.infrastructure.adapter.out.rest.dto.WeatherResponseDto;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient
@Path("/data/2.5/weather")
public interface ClimaExternalClient {

    @GET
    Uni<WeatherResponseDto> obtenerClima(
            @QueryParam("lat") Double lat,
            @QueryParam("lon") Double lon,
            @QueryParam("appid") String apiKey,
            @QueryParam("units") String units,
            @QueryParam("lang") String lang
    );
}
