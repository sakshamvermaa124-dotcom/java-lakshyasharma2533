package com.app.service;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.app.dto.CreateUserRequest;
import com.app.dto.UserResponse;
import com.app.exception.ResourceNotFoundException;
import com.app.exception.ValidationException;
import com.app.model.User;
import com.app.repository.UserRepository;

public class UserServiceImpl implements UserService {
    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse createUser(CreateUserRequest request) {
        log.info("Processing user creation for email: {}", request.email());
        validateRequest(request);

        if (userRepository.findByEmail(request.email()).isPresent()) {
            throw new ValidationException("Email is already registered: " + request.email());
        }

        String id = UUID.randomUUID().toString();
        User user = new User(id, request.name(), request.email());
        userRepository.save(user);

        log.info("Successfully registered user ID: {}", id);
        return new UserResponse(user.id(), user.name(), user.email());
    }

    @Override
    public UserResponse getUserById(String id) {
        log.info("Retrieving user ID: {}", id);
        if (id == null || id.isBlank()) {
            throw new ValidationException("User ID cannot be blank");
        }

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + id));

        return new UserResponse(user.id(), user.name(), user.email());
    }

    private void validateRequest(CreateUserRequest req) {
        if (req == null) {
            throw new ValidationException("Request body cannot be null");
        }
        if (req.name() == null || req.name().trim().isEmpty()) {
            throw new ValidationException("User name is required");
        }
        if (req.email() == null || !req.email().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new ValidationException("A valid email address is required");
        }
    }
}