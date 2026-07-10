package com.api.infrastructure.adapter.out.rest;

import com.api.application.port.out.UsuarioProviderPort;
import com.api.domain.exception.ServicioExternoException;
import com.api.domain.model.Usuario;
import com.api.infrastructure.adapter.out.rest.mapper.UsuarioExternalMapper;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;

@ApplicationScoped
public class UsuarioProviderAdapter implements UsuarioProviderPort {

    private final UsuarioExternalClient client;
    private final UsuarioExternalMapper mapper;

    public UsuarioProviderAdapter(@RestClient UsuarioExternalClient client, UsuarioExternalMapper mapper) {
        this.client = client;
        this.mapper = mapper;
    }

    @Override
    public Uni<List<Usuario>> listarTodos() {
        return client.listarTodos()
                .map(dtos -> dtos.stream().map(mapper::toDomain).toList())
                .onFailure().transform(this::wrapError);
    }

    @Override
    public Uni<Usuario> buscarPorId(Long id) {
        return client.buscarPorId(id)
                .map(mapper::toDomain)
                .onFailure().transform(this::wrapError);
    }

    @Override
    public Uni<Usuario> crear(Usuario usuario) {
        return client.crear(mapper.toDto(usuario))
                .map(mapper::toDomain)
                .onFailure().transform(this::wrapError);
    }

    @Override
    public Uni<Usuario> actualizar(Long id, Usuario usuario) {
        return client.actualizar(id, mapper.toDto(usuario))
                .map(mapper::toDomain)
                .onFailure().transform(this::wrapError);
    }

    @Override
    public Uni<Void> eliminar(Long id) {
        return client.eliminar(id)
                .onFailure().transform(this::wrapError);
    }

    private ServicioExternoException wrapError(Throwable error) {
        return new ServicioExternoException("Error al comunicarse con GoRest: " + error.getMessage(), error);
    }
}
