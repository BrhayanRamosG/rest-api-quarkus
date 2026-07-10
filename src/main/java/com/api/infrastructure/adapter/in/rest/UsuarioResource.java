package com.api.infrastructure.adapter.in.rest;

import com.api.application.port.in.CrudUsuarioUseCase;
import com.api.infrastructure.adapter.in.rest.dto.UsuarioRequestDto;
import com.api.infrastructure.adapter.in.rest.dto.UsuarioResponseDto;
import com.api.infrastructure.adapter.in.rest.mapper.UsuarioResponseMapper;
import io.smallrye.mutiny.Uni;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;

@Path("/v1/usuarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioResource {

    private final CrudUsuarioUseCase useCase;
    private final UsuarioResponseMapper mapper;

    public UsuarioResource(CrudUsuarioUseCase useCase, UsuarioResponseMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }

    @GET
    public Uni<List<UsuarioResponseDto>> listarTodos() {
        return useCase.listarTodos()
                .map(usuarios -> usuarios.stream().map(mapper::toResponse).toList());
    }

    @GET
    @Path("/{id}")
    public Uni<UsuarioResponseDto> buscarPorId(@PathParam("id") Long id) {
        return useCase.buscarPorId(id)
                .map(mapper::toResponse);
    }

    @POST
    public Uni<Response> crear(@Valid UsuarioRequestDto request) {
        return useCase.crear(mapper.toDomain(request))
                .map(usuario -> Response
                        .created(URI.create("/api/v1/usuarios/" + usuario.id()))
                        .entity(mapper.toResponse(usuario))
                        .build());
    }

    @PUT
    @Path("/{id}")
    public Uni<UsuarioResponseDto> actualizar(@PathParam("id") Long id, @Valid UsuarioRequestDto request) {
        return useCase.actualizar(id, mapper.toDomain(request))
                .map(mapper::toResponse);
    }

    @DELETE
    @Path("/{id}")
    public Uni<Response> eliminar(@PathParam("id") Long id) {
        return useCase.eliminar(id)
                .map(ignored -> Response.noContent().build());
    }
}
