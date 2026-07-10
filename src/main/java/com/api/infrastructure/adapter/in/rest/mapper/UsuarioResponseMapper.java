package com.api.infrastructure.adapter.in.rest.mapper;

import com.api.domain.model.Usuario;
import com.api.infrastructure.adapter.in.rest.dto.UsuarioRequestDto;
import com.api.infrastructure.adapter.in.rest.dto.UsuarioResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "jakarta-cdi")
public interface UsuarioResponseMapper {

    UsuarioResponseDto toResponse(Usuario domain);

    @Mapping(target = "id", ignore = true)
    Usuario toDomain(UsuarioRequestDto dto);
}
