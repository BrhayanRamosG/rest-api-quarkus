package com.api.application.usecase;

import com.api.application.port.out.UsuarioProviderPort;
import com.api.domain.model.Usuario;
import io.smallrye.mutiny.Uni;
import io.smallrye.mutiny.helpers.test.UniAssertSubscriber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class CrudUsuarioUseCaseImplTest {

    private UsuarioProviderPort usuarioProvider;
    private CrudUsuarioUseCaseImpl useCase;

    private Usuario crearUsuario(Long id, String nombre) {
        return new Usuario(id, nombre, nombre.toLowerCase() + "@example.com", "male", "active");
    }

    @BeforeEach
    void setUp() {
        usuarioProvider = Mockito.mock(UsuarioProviderPort.class);
        useCase = new CrudUsuarioUseCaseImpl(usuarioProvider);
    }

    @Test
    void testListarTodos_RetornarListaDeUsuarios() {
        var usuarios = List.of(
                crearUsuario(1L, "Juan"),
                crearUsuario(2L, "María")
        );

        when(usuarioProvider.listarTodos()).thenReturn(Uni.createFrom().item(usuarios));

        var resultado = useCase.listarTodos()
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted()
                .getItem();

        assertEquals(2, resultado.size());
        assertEquals("Juan", resultado.get(0).nombre());
        verify(usuarioProvider).listarTodos();
    }

    @Test
    void testListarTodos_RetornarListaVacia() {
        when(usuarioProvider.listarTodos()).thenReturn(Uni.createFrom().item(List.of()));

        var resultado = useCase.listarTodos()
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted()
                .getItem();

        assertTrue(resultado.isEmpty());
    }

    @Test
    void testBuscarPorId_RetornarUsuario() {
        var usuario = crearUsuario(1L, "Juan");

        when(usuarioProvider.buscarPorId(1L)).thenReturn(Uni.createFrom().item(usuario));

        var resultado = useCase.buscarPorId(1L)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted()
                .getItem();

        assertEquals("Juan", resultado.nombre());
        assertEquals("juan@example.com", resultado.email());
        verify(usuarioProvider).buscarPorId(1L);
    }

    @Test
    void testCrear_InvocarProviderYRetornarUsuarioCreado() {
        var usuarioInput = new Usuario(null, "Pedro", "pedro@example.com", "male", "active");
        var usuarioCreado = new Usuario(10L, "Pedro", "pedro@example.com", "male", "active");

        when(usuarioProvider.crear(usuarioInput)).thenReturn(Uni.createFrom().item(usuarioCreado));

        var resultado = useCase.crear(usuarioInput)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted()
                .getItem();

        assertEquals(10L, resultado.id());
        assertEquals("Pedro", resultado.nombre());
        verify(usuarioProvider).crear(usuarioInput);
    }

    @Test
    void testActualizar_InvocarProviderConIdYUsuario() {
        var usuario = new Usuario(null, "Pedro Actualizado", "pedro@example.com", "male", "inactive");
        var usuarioActualizado = new Usuario(5L, "Pedro Actualizado", "pedro@example.com", "male", "inactive");

        when(usuarioProvider.actualizar(eq(5L), any(Usuario.class))).thenReturn(Uni.createFrom().item(usuarioActualizado));

        var resultado = useCase.actualizar(5L, usuario)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted()
                .getItem();

        assertEquals("Pedro Actualizado", resultado.nombre());
        assertEquals("inactive", resultado.estado());
        verify(usuarioProvider).actualizar(5L, usuario);
    }

    @Test
    void testEliminar_InvocarProviderConId() {
        when(usuarioProvider.eliminar(3L)).thenReturn(Uni.createFrom().voidItem());

        useCase.eliminar(3L)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted();

        verify(usuarioProvider).eliminar(3L);
    }

    @Test
    void testBuscarPorId_PropagarError() {
        when(usuarioProvider.buscarPorId(99L)).thenReturn(Uni.createFrom().failure(new RuntimeException("No encontrado")));

        useCase.buscarPorId(99L)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertFailedWith(RuntimeException.class, "No encontrado");
    }
}
