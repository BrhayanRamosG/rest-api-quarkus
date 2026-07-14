package com.api.infrastructure.adapter.out.rest;

import com.api.domain.exception.ExternalServiceException;
import com.api.domain.model.User;
import com.api.infrastructure.adapter.out.rest.dto.UserGoRestDto;
import com.api.infrastructure.adapter.out.rest.mapper.UserExternalMapper;
import io.smallrye.mutiny.Uni;
import io.smallrye.mutiny.helpers.test.UniAssertSubscriber;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserProviderAdapterTest {

    @Mock
    private UserExternalClient client;

    @Mock
    private UserExternalMapper mapper;

    @InjectMocks
    private UserProviderAdapter adapter;

    @Test
    void listAll_shouldReturnMappedUsers() {
        var dto1 = new UserGoRestDto(1L, "John", "john@mail.com", "male", "active");
        var dto2 = new UserGoRestDto(2L, "Jane", "jane@mail.com", "female", "active");
        var user1 = new User(1L, "John", "john@mail.com", "male", "active");
        var user2 = new User(2L, "Jane", "jane@mail.com", "female", "active");

        when(client.listAll()).thenReturn(Uni.createFrom().item(List.of(dto1, dto2)));
        when(mapper.toDomain(dto1)).thenReturn(user1);
        when(mapper.toDomain(dto2)).thenReturn(user2);

        var result = adapter.listAll()
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted()
                .getItem();

        assertEquals(2, result.size());
        assertEquals("John", result.get(0).name());
        verify(client).listAll();
    }

    @Test
    void listAll_whenClientFails_shouldWrapError() {
        when(client.listAll()).thenReturn(Uni.createFrom().failure(new RuntimeException("Server error")));

        adapter.listAll()
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertFailedWith(ExternalServiceException.class, "Failed to communicate with GoRest");
    }

    @Test
    void findById_shouldReturnMappedUser() {
        var dto = new UserGoRestDto(1L, "John", "john@mail.com", "male", "active");
        var user = new User(1L, "John", "john@mail.com", "male", "active");

        when(client.findById(1L)).thenReturn(Uni.createFrom().item(dto));
        when(mapper.toDomain(dto)).thenReturn(user);

        var result = adapter.findById(1L)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted()
                .getItem();

        assertEquals("John", result.name());
        verify(client).findById(1L);
    }

    @Test
    void findById_whenClientFails_shouldWrapError() {
        when(client.findById(99L)).thenReturn(Uni.createFrom().failure(new RuntimeException("Not found")));

        adapter.findById(99L)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertFailedWith(ExternalServiceException.class, "Failed to communicate with GoRest");
    }

    @Test
    void create_shouldMapAndCallClient() {
        var user = new User(null, "Pedro", "pedro@mail.com", "male", "active");
        var dtoToSend = new UserGoRestDto(null, "Pedro", "pedro@mail.com", "male", "active");
        var dtoResponse = new UserGoRestDto(10L, "Pedro", "pedro@mail.com", "male", "active");
        var createdUser = new User(10L, "Pedro", "pedro@mail.com", "male", "active");

        when(mapper.toDto(user)).thenReturn(dtoToSend);
        when(client.create(dtoToSend)).thenReturn(Uni.createFrom().item(dtoResponse));
        when(mapper.toDomain(dtoResponse)).thenReturn(createdUser);

        var result = adapter.create(user)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted()
                .getItem();

        assertEquals(10L, result.id());
        verify(mapper).toDto(user);
        verify(client).create(dtoToSend);
        verify(mapper).toDomain(dtoResponse);
    }

    @Test
    void create_whenClientFails_shouldWrapError() {
        var user = new User(null, "Pedro", "pedro@mail.com", "male", "active");
        var dto = new UserGoRestDto(null, "Pedro", "pedro@mail.com", "male", "active");

        when(mapper.toDto(user)).thenReturn(dto);
        when(client.create(dto)).thenReturn(Uni.createFrom().failure(new RuntimeException("Validation error")));

        adapter.create(user)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertFailedWith(ExternalServiceException.class, "Failed to communicate with GoRest");
    }

    @Test
    void update_shouldMapAndCallClient() {
        var user = new User(null, "Pedro Updated", "pedro@mail.com", "male", "inactive");
        var dtoToSend = new UserGoRestDto(null, "Pedro Updated", "pedro@mail.com", "male", "inactive");
        var dtoResponse = new UserGoRestDto(5L, "Pedro Updated", "pedro@mail.com", "male", "inactive");
        var updatedUser = new User(5L, "Pedro Updated", "pedro@mail.com", "male", "inactive");

        when(mapper.toDto(user)).thenReturn(dtoToSend);
        when(client.update(5L, dtoToSend)).thenReturn(Uni.createFrom().item(dtoResponse));
        when(mapper.toDomain(dtoResponse)).thenReturn(updatedUser);

        var result = adapter.update(5L, user)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted()
                .getItem();

        assertEquals("Pedro Updated", result.name());
        assertEquals("inactive", result.status());
        verify(client).update(5L, dtoToSend);
    }

    @Test
    void update_whenClientFails_shouldWrapError() {
        var user = new User(null, "Pedro", "pedro@mail.com", "male", "active");
        var dto = new UserGoRestDto(null, "Pedro", "pedro@mail.com", "male", "active");

        when(mapper.toDto(user)).thenReturn(dto);
        when(client.update(5L, dto)).thenReturn(Uni.createFrom().failure(new RuntimeException("Error")));

        adapter.update(5L, user)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertFailedWith(ExternalServiceException.class, "Failed to communicate with GoRest");
    }

    @Test
    void delete_shouldCallClient() {
        when(client.delete(3L)).thenReturn(Uni.createFrom().voidItem());

        adapter.delete(3L)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted();

        verify(client).delete(3L);
    }

    @Test
    void delete_whenClientFails_shouldWrapError() {
        when(client.delete(3L)).thenReturn(Uni.createFrom().failure(new RuntimeException("Error")));

        adapter.delete(3L)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertFailedWith(ExternalServiceException.class, "Failed to communicate with GoRest");
    }
}
