package com.api.infrastructure.adapter.in.rest.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.time.Instant;

@RegisterForReflection
public record ErrorResponseDto(Integer code, String message, Instant timestamp) {}
