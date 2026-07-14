package com.api.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UserRequestDto(
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank @Pattern(regexp = "male|female", message = "must be 'male' or 'female'") String gender,
        @NotBlank @Pattern(regexp = "active|inactive", message = "must be 'active' or 'inactive'") String status
) {}
