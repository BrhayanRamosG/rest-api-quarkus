package com.api.infrastructure.adapter.out.rest;

import jakarta.ws.rs.core.MultivaluedHashMap;
import jakarta.ws.rs.core.MultivaluedMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GoRestAuthHeaderFactoryTest {

    private GoRestAuthHeaderFactory factory;

    @BeforeEach
    void setUp() throws Exception {
        factory = new GoRestAuthHeaderFactory();
        Field tokenField = GoRestAuthHeaderFactory.class.getDeclaredField("token");
        tokenField.setAccessible(true);
        tokenField.set(factory, "test-token-123");
    }

    @Test
    void update_shouldAddAuthorizationHeader() {
        MultivaluedMap<String, String> incoming = new MultivaluedHashMap<>();
        MultivaluedMap<String, String> outgoing = new MultivaluedHashMap<>();

        MultivaluedMap<String, String> result = factory.update(incoming, outgoing);

        assertTrue(result.containsKey("Authorization"));
        assertEquals("Bearer test-token-123", result.getFirst("Authorization"));
    }

    @Test
    void update_shouldPreserveExistingOutgoingHeaders() {
        MultivaluedMap<String, String> incoming = new MultivaluedHashMap<>();
        MultivaluedMap<String, String> outgoing = new MultivaluedHashMap<>();
        outgoing.putSingle("Content-Type", "application/json");

        MultivaluedMap<String, String> result = factory.update(incoming, outgoing);

        assertEquals("application/json", result.getFirst("Content-Type"));
        assertEquals("Bearer test-token-123", result.getFirst("Authorization"));
    }

    @Test
    void update_shouldUseBearerPrefix() {
        MultivaluedMap<String, String> incoming = new MultivaluedHashMap<>();
        MultivaluedMap<String, String> outgoing = new MultivaluedHashMap<>();

        MultivaluedMap<String, String> result = factory.update(incoming, outgoing);

        assertTrue(result.getFirst("Authorization").startsWith("Bearer "));
    }
}
