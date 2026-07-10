package com.api.infrastructure.adapter.in.rest.dto;

public record UsuarioResponseDto(
        Long id,
        String nombre,
        String email,
        String genero,
        String estado
) {
}
