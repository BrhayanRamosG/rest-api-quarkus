package com.api.infrastructure.adapter.out.rest;

import com.api.infrastructure.adapter.out.rest.dto.UserGoRestDto;
import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.annotation.RegisterClientHeaders;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@RegisterRestClient(configKey = "gorest-api")
@RegisterClientHeaders(GoRestAuthHeaderFactory.class)
@Path("/public/v2/users")
public interface UserExternalClient {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    Uni<List<UserGoRestDto>> listAll();

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    Uni<UserGoRestDto> findById(@PathParam("id") Long id);

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    Uni<UserGoRestDto> create(UserGoRestDto user);

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    Uni<UserGoRestDto> update(@PathParam("id") Long id, UserGoRestDto user);

    @DELETE
    @Path("/{id}")
    Uni<Void> delete(@PathParam("id") Long id);
}
