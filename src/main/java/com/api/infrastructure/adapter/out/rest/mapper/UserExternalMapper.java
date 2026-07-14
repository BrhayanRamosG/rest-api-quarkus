package com.api.infrastructure.adapter.out.rest.mapper;

import com.api.domain.model.User;
import com.api.infrastructure.adapter.out.rest.dto.UserGoRestDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "jakarta-cdi")
public interface UserExternalMapper {

    User toDomain(UserGoRestDto dto);

    UserGoRestDto toDto(User domain);
}
