package com.api.application.port.in;

import io.smallrye.mutiny.Uni;

@FunctionalInterface
public interface DeleteUserUseCase {

    Uni<Void> delete(Long id);
}
