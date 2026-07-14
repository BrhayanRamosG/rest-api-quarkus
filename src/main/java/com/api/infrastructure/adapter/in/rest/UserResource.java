package com.api.infrastructure.adapter.in.rest;

import com.api.application.port.in.CreateUserUseCase;
import com.api.application.port.in.DeleteUserUseCase;
import com.api.application.port.in.FindUserUseCase;
import com.api.application.port.in.ListUsersUseCase;
import com.api.application.port.in.UpdateUserUseCase;
import com.api.infrastructure.adapter.in.rest.dto.UserRequestDto;
import com.api.infrastructure.adapter.in.rest.dto.UserResponseDto;
import com.api.infrastructure.adapter.in.rest.mapper.UserResponseMapper;
import io.smallrye.mutiny.Uni;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;

import java.net.URI;
import java.util.List;

@Path("/v1/users")
@RequiredArgsConstructor
public class UserResource {

    private final ListUsersUseCase listUsersUseCase;
    private final FindUserUseCase findUserUseCase;
    private final CreateUserUseCase createUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;
    private final UserResponseMapper mapper;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Uni<List<UserResponseDto>> listAll() {
        return listUsersUseCase.listAll()
                .map(users -> users.stream().map(mapper::toResponse).toList());
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Uni<UserResponseDto> findById(@PathParam("id") Long id) {
        return findUserUseCase.findById(id)
                .map(mapper::toResponse);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Uni<Response> create(@Valid UserRequestDto request) {
        return createUserUseCase.create(mapper.toDomain(request))
                .map(user -> Response
                        .created(URI.create("/api/v1/users/" + user.id()))
                        .entity(mapper.toResponse(user))
                        .build());
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Uni<UserResponseDto> update(@PathParam("id") Long id, @Valid UserRequestDto request) {
        return updateUserUseCase.update(id, mapper.toDomain(request))
                .map(mapper::toResponse);
    }

    @DELETE
    @Path("/{id}")
    public Uni<Response> delete(@PathParam("id") Long id) {
        return deleteUserUseCase.delete(id)
                .map(ignored -> Response.noContent().build());
    }
}
