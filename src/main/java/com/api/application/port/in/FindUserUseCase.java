package com.api.application.port.in;

import com.api.domain.model.User;
import io.smallrye.mutiny.Uni;

@FunctionalInterface
public interface FindUserUseCase {

    Uni<User> findById(Long id);
}
