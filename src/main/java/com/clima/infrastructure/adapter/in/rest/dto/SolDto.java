package com.clima.infrastructure.adapter.in.rest.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class SolDto {

    String amanecer;
    String atardecer;
}
