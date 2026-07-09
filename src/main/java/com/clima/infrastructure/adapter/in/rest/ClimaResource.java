package com.clima.infrastructure.adapter.in.rest;

import com.clima.application.port.in.ConsultarClimaUseCase;
import com.clima.domain.model.Coordenadas;
import com.clima.infrastructure.adapter.in.rest.dto.ClimaResponseDto;
import com.clima.infrastructure.adapter.in.rest.mapper.ClimaResponseMapper;
import io.smallrye.mutiny.Uni;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/v1/clima")
@Produces(MediaType.APPLICATION_JSON)
public class ClimaResource {

    private final ConsultarClimaUseCase consultarClimaUseCase;
    private final ClimaResponseMapper responseMapper;

    public ClimaResource(ConsultarClimaUseCase consultarClimaUseCase, ClimaResponseMapper responseMapper) {
        this.consultarClimaUseCase = consultarClimaUseCase;
        this.responseMapper = responseMapper;
    }

    @GET
    public Uni<ClimaResponseDto> obtenerClima(
            @QueryParam("lat") @NotNull @Min(-90) @Max(90) Double lat,
            @QueryParam("lon") @NotNull @Min(-180) @Max(180) Double lon) {

        return consultarClimaUseCase
                .consultarPorCoordenadas(new Coordenadas(lat, lon))
                .map(responseMapper::toResponse);
    }
}
