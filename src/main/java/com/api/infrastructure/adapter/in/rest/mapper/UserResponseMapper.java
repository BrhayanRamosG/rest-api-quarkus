package com.api.infrastructure.adapter.in.rest.mapper;

import com.api.domain.model.User;
import com.api.infrastructure.adapter.in.rest.dto.UserRequestDto;
import com.api.infrastructure.adapter.in.rest.dto.UserResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "jakarta-cdi")
public interface UserResponseMapper {

    UserResponseDto toResponse(User domain);

    @Mapping(target = "id", ignore = true)
    User toDomain(UserRequestDto dto);
}
