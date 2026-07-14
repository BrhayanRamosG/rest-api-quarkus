package com.api.infrastructure.adapter.out.rest.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UserGoRestDto(Long id, String name, String email, String gender, String status) {}
