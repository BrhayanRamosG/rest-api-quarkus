package com.api.application.usecase;

import com.api.application.port.in.CreateUserUseCase;
import com.api.application.port.in.DeleteUserUseCase;
import com.api.application.port.in.FindUserUseCase;
import com.api.application.port.in.ListUsersUseCase;
import com.api.application.port.in.UpdateUserUseCase;
import com.api.application.port.out.UserProviderPort;
import com.api.domain.model.User;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;

import java.util.List;

@ApplicationScoped
@RequiredArgsConstructor
public class UserService implements ListUsersUseCase, FindUserUseCase,
        CreateUserUseCase, UpdateUserUseCase, DeleteUserUseCase {

    private final UserProviderPort userProvider;

    @Override
    public Uni<List<User>> listAll() {
        return userProvider.listAll();
    }

    @Override
    public Uni<User> findById(Long id) {
        return userProvider.findById(id);
    }

    @Override
    public Uni<User> create(User user) {
        return userProvider.create(user);
    }

    @Override
    public Uni<User> update(Long id, User user) {
        return userProvider.update(id, user);
    }

    @Override
    public Uni<Void> delete(Long id) {
        return userProvider.delete(id);
    }
}
