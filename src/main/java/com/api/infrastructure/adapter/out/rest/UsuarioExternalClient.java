package com.api.infrastructure.adapter.out.rest;

import com.api.infrastructure.adapter.out.rest.dto.UsuarioGoRestDto;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.annotation.RegisterClientHeaders;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@RegisterRestClient(configKey = "gorest-api")
@RegisterClientHeaders(GoRestAuthHeaderFactory.class)
@Path("/public/v2/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface UsuarioExternalClient {
    @GET
    Uni<List<UsuarioGoRestDto>> listarTodos();

    @GET
    @Path("/{id}")
    Uni<UsuarioGoRestDto> buscarPorId(@PathParam("id") Long id);

    @POST
    Uni<UsuarioGoRestDto> crear(UsuarioGoRestDto usuario);

    @PUT
    @Path("/{id}")
    Uni<UsuarioGoRestDto> actualizar(@PathParam("id") Long id, UsuarioGoRestDto usuario);

    @DELETE
    @Path("/{id}")
    Uni<Void> eliminar(@PathParam("id") Long id);
}
