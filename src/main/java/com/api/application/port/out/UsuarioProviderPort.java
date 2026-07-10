package com.api.application.port.out;

import com.api.domain.model.Usuario;
import io.smallrye.mutiny.Uni;

import java.util.List;

public interface UsuarioProviderPort {
    Uni<List<Usuario>> listarTodos();

    Uni<Usuario> buscarPorId(Long id);

    Uni<Usuario> crear(Usuario usuario);

    Uni<Usuario> actualizar(Long id, Usuario usuario);

    Uni<Void> eliminar(Long id);
}
