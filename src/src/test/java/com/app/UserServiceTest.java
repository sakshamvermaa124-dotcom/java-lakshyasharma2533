package com.app;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.app.dto.CreateUserRequest;
import com.app.dto.UserResponse;
import com.app.exception.ResourceNotFoundException;
import com.app.exception.ValidationException;
import com.app.repository.InMemoryUserRepository;
import com.app.service.UserService;
import com.app.service.UserServiceImpl;

class UserServiceTest {

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserServiceImpl(new InMemoryUserRepository());
    }

    @Test
    void shouldCreateUserSuccessfully() {
        CreateUserRequest req = new CreateUserRequest("John Doe", "john@example.com");
        UserResponse res = userService.createUser(req);

        assertNotNull(res.id());
        assertEquals("John Doe", res.name());
        assertEquals("john@example.com", res.email());
    }

    @Test
    void shouldThrowValidationExceptionWhenEmailInvalid() {
        CreateUserRequest req = new CreateUserRequest("John Doe", "invalid-email");
        ValidationException ex = assertThrows(ValidationException.class, () -> userService.createUser(req));
        assertEquals("VALIDATION_FAILED", ex.getErrorCode());
    }

    @Test
    void shouldThrowValidationExceptionOnDuplicateEmail() {
        CreateUserRequest req = new CreateUserRequest("John Doe", "john@example.com");
        userService.createUser(req);

        assertThrows(ValidationException.class, () -> userService.createUser(req));
    }

    @Test
    void shouldThrowResourceNotFoundExceptionWhenIdDoesNotExist() {
        ResourceNotFoundException ex = assertThrows(ResourceNotFoundException.class, () -> userService.getUserById("unknown-id"));
        assertEquals("RESOURCE_NOT_FOUND", ex.getErrorCode());
    }
}