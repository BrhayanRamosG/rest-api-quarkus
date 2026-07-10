package com.api.infrastructure.adapter.out.rest.mapper;

import com.api.domain.model.Usuario;
import com.api.infrastructure.adapter.out.rest.dto.UsuarioGoRestDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioExternalMapperTest {

    private UsuarioExternalMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(UsuarioExternalMapper.class);
    }

    @Test
    void testToDomain_MapearCorrectamente() {
        var dto = new UsuarioGoRestDto(1L, "Juan Pérez", "juan@example.com", "male", "active");
        var resultado = mapper.toDomain(dto);

        assertEquals(1L, resultado.id());
        assertEquals("Juan Pérez", resultado.nombre());
        assertEquals("juan@example.com", resultado.email());
        assertEquals("male", resultado.genero());
        assertEquals("active", resultado.estado());
    }

    @Test
    void testToDto_MapearCorrectamente() {
        var domain = new Usuario(5L, "María López", "maria@example.com", "female", "inactive");
        var resultado = mapper.toDto(domain);

        assertEquals(5L, resultado.id());
        assertEquals("María López", resultado.name());
        assertEquals("maria@example.com", resultado.email());
        assertEquals("female", resultado.gender());
        assertEquals("inactive", resultado.status());
    }

    @Test
    void testToDomain_RetornarNull() {
        assertNull(mapper.toDomain(null));
    }

    @Test
    void testToDto_RetornarNull() {
        assertNull(mapper.toDto(null));
    }

    @Test
    void testToDomain_Idempotente() {
        var original = new UsuarioGoRestDto(3L, "Test User", "test@mail.com", "male", "active");
        var domain = mapper.toDomain(original);
        var resultado = mapper.toDto(domain);

        assertEquals(original.id(), resultado.id());
        assertEquals(original.name(), resultado.name());
        assertEquals(original.email(), resultado.email());
        assertEquals(original.gender(), resultado.gender());
        assertEquals(original.status(), resultado.status());
    }
}
