package com.api.application.port.in;

import com.api.domain.model.User;
import io.smallrye.mutiny.Uni;

@FunctionalInterface
public interface CreateUserUseCase {

    Uni<User> create(User user);
}
