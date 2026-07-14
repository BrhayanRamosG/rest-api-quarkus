package com.api.application.port.out;

import com.api.domain.model.User;
import io.smallrye.mutiny.Uni;

import java.util.List;

public interface UserProviderPort {

    Uni<List<User>> listAll();

    Uni<User> findById(Long id);

    Uni<User> create(User user);

    Uni<User> update(Long id, User user);

    Uni<Void> delete(Long id);
}
