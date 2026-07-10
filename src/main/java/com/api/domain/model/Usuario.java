package com.api.domain.model;

public record Usuario(
        Long id,
        String nombre,
        String email,
        String genero,
        String estado
) {
}
