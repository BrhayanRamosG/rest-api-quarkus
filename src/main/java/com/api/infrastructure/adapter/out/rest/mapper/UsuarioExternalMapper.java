package com.api.infrastructure.adapter.out.rest.mapper;

import com.api.domain.model.Usuario;
import com.api.infrastructure.adapter.out.rest.dto.UsuarioGoRestDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "jakarta-cdi")
public interface UsuarioExternalMapper {
    @Mapping(target = "nombre", source = "name")
    @Mapping(target = "genero", source = "gender")
    @Mapping(target = "estado", source = "status")
    Usuario toDomain(UsuarioGoRestDto dto);

    @Mapping(target = "name", source = "nombre")
    @Mapping(target = "gender", source = "genero")
    @Mapping(target = "status", source = "estado")
    UsuarioGoRestDto toDto(Usuario domain);
}
