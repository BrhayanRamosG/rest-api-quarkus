package com.api.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UsuarioRequestDto(
        @NotBlank String nombre,
        @NotBlank @Email String email,
        @NotBlank @Pattern(regexp = "male|female", message = "debe ser 'male' o 'female'") String genero,
        @NotBlank @Pattern(regexp = "active|inactive", message = "debe ser 'active' o 'inactive'") String estado
) {
}
