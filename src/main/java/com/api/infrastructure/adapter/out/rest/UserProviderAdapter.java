package com.api.infrastructure.adapter.out.rest;

import com.api.application.port.out.UserProviderPort;
import com.api.domain.exception.ExternalServiceException;
import com.api.domain.model.User;
import com.api.infrastructure.adapter.out.rest.mapper.UserExternalMapper;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;

@ApplicationScoped
public class UserProviderAdapter implements UserProviderPort {

    private final UserExternalClient client;
    private final UserExternalMapper mapper;

    public UserProviderAdapter(@RestClient UserExternalClient client, UserExternalMapper mapper) {
        this.client = client;
        this.mapper = mapper;
    }

    @Override
    public Uni<List<User>> listAll() {
        return client.listAll()
                .map(dtos -> dtos.stream().map(mapper::toDomain).toList())
                .onFailure().transform(this::wrapError);
    }

    @Override
    public Uni<User> findById(Long id) {
        return client.findById(id)
                .map(mapper::toDomain)
                .onFailure().transform(this::wrapError);
    }

    @Override
    public Uni<User> create(User user) {
        return client.create(mapper.toDto(user))
                .map(mapper::toDomain)
                .onFailure().transform(this::wrapError);
    }

    @Override
    public Uni<User> update(Long id, User user) {
        return client.update(id, mapper.toDto(user))
                .map(mapper::toDomain)
                .onFailure().transform(this::wrapError);
    }

    @Override
    public Uni<Void> delete(Long id) {
        return client.delete(id)
                .onFailure().transform(this::wrapError);
    }

    private ExternalServiceException wrapError(Throwable error) {
        return new ExternalServiceException("Failed to communicate with GoRest: " + error.getMessage(), error);
    }
}
