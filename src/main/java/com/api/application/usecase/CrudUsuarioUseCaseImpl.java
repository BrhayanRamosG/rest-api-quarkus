package com.api.application.usecase;

import com.api.application.port.in.CrudUsuarioUseCase;
import com.api.application.port.out.UsuarioProviderPort;
import com.api.domain.model.Usuario;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class CrudUsuarioUseCaseImpl implements CrudUsuarioUseCase {

    private final UsuarioProviderPort usuarioProvider;

    public CrudUsuarioUseCaseImpl(UsuarioProviderPort usuarioProvider) {
        this.usuarioProvider = usuarioProvider;
    }

    @Override
    public Uni<List<Usuario>> listarTodos() {
        return usuarioProvider.listarTodos();
    }

    @Override
    public Uni<Usuario> buscarPorId(Long id) {
        return usuarioProvider.buscarPorId(id);
    }

    @Override
    public Uni<Usuario> crear(Usuario usuario) {
        return usuarioProvider.crear(usuario);
    }

    @Override
    public Uni<Usuario> actualizar(Long id, Usuario usuario) {
        return usuarioProvider.actualizar(id, usuario);
    }

    @Override
    public Uni<Void> eliminar(Long id) {
        return usuarioProvider.eliminar(id);
    }
}
