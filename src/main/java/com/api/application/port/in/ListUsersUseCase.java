package com.api.application.port.in;

import com.api.domain.model.User;
import io.smallrye.mutiny.Uni;

import java.util.List;

@FunctionalInterface
public interface ListUsersUseCase {

    Uni<List<User>> listAll();
}
