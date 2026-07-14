package com.api.application.usecase;

import com.api.application.port.out.UserProviderPort;
import com.api.domain.model.User;
import io.smallrye.mutiny.Uni;
import io.smallrye.mutiny.helpers.test.UniAssertSubscriber;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserProviderPort userProvider;

    @InjectMocks
    private UserService service;

    @Test
    void listAll_shouldDelegateToProvider() {
        when(userProvider.listAll()).thenReturn(Uni.createFrom().item(List.of(createUser(1L, "John"))));

        service.listAll()
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted();

        verify(userProvider).listAll();
    }

    @Test
    void findById_shouldDelegateToProvider() {
        when(userProvider.findById(1L)).thenReturn(Uni.createFrom().item(createUser(1L, "John")));

        service.findById(1L)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted();

        verify(userProvider).findById(1L);
    }

    @Test
    void create_shouldDelegateToProvider() {
        var user = createUser(null, "Pedro");
        when(userProvider.create(user)).thenReturn(Uni.createFrom().item(createUser(10L, "Pedro")));

        service.create(user)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted();

        verify(userProvider).create(user);
    }

    @Test
    void update_shouldDelegateToProvider() {
        var user = createUser(null, "Pedro Updated");
        when(userProvider.update(eq(5L), any(User.class))).thenReturn(Uni.createFrom().item(createUser(5L, "Pedro Updated")));

        service.update(5L, user)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted();

        verify(userProvider).update(5L, user);
    }

    @Test
    void delete_shouldDelegateToProvider() {
        when(userProvider.delete(3L)).thenReturn(Uni.createFrom().voidItem());

        service.delete(3L)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted();

        verify(userProvider).delete(3L);
    }

    @Test
    void findById_shouldPropagateError() {
        when(userProvider.findById(99L)).thenReturn(Uni.createFrom().failure(new RuntimeException("Not found")));

        service.findById(99L)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertFailedWith(RuntimeException.class, "Not found");
    }

    private User createUser(Long id, String name) {
        return new User(id, name, name.toLowerCase() + "@example.com", "male", "active");
    }
}
