package com.api.infrastructure.adapter.out.rest.mapper;

import com.api.domain.model.User;
import com.api.infrastructure.adapter.out.rest.dto.UserGoRestDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.*;

class UserExternalMapperTest {

    private UserExternalMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(UserExternalMapper.class);
    }

    @Test
    void toDomain_shouldMapCorrectly() {
        var dto = new UserGoRestDto(1L, "John Doe", "john@example.com", "male", "active");

        User result = mapper.toDomain(dto);

        assertEquals(1L, result.id());
        assertEquals("John Doe", result.name());
        assertEquals("john@example.com", result.email());
        assertEquals("male", result.gender());
        assertEquals("active", result.status());
    }

    @Test
    void toDto_shouldMapCorrectly() {
        var domain = new User(5L, "Jane Smith", "jane@example.com", "female", "inactive");

        UserGoRestDto result = mapper.toDto(domain);

        assertEquals(5L, result.id());
        assertEquals("Jane Smith", result.name());
        assertEquals("jane@example.com", result.email());
        assertEquals("female", result.gender());
        assertEquals("inactive", result.status());
    }

    @Test
    void toDomain_shouldReturnNullForNull() {
        assertNull(mapper.toDomain(null));
    }

    @Test
    void toDto_shouldReturnNullForNull() {
        assertNull(mapper.toDto(null));
    }

    @Test
    void toDomain_thenToDto_shouldBeIdempotent() {
        var original = new UserGoRestDto(3L, "Test User", "test@mail.com", "male", "active");

        User domain = mapper.toDomain(original);
        UserGoRestDto result = mapper.toDto(domain);

        assertEquals(original.id(), result.id());
        assertEquals(original.name(), result.name());
        assertEquals(original.email(), result.email());
        assertEquals(original.gender(), result.gender());
        assertEquals(original.status(), result.status());
    }
}
