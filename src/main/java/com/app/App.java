package com.app;

import com.app.dto.CreateUserRequest;
import com.app.dto.ErrorResponse;
import com.app.dto.UserResponse;
import com.app.exception.AppException;
import com.app.repository.InMemoryUserRepository;
import com.app.service.UserService;
import com.app.service.UserServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {
    private static final Logger log = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        log.info("Bootstrapping Application Foundation...");

        UserService userService = new UserServiceImpl(new InMemoryUserRepository());

        // Success Flow
        try {
            UserResponse user = userService.createUser(new CreateUserRequest("Alice Developer", "alice@example.com"));
            log.info("Result: Created User -> {}", user);

            UserResponse fetched = userService.getUserById(user.id());
            log.info("Result: Fetched User -> {}", fetched);
        } catch (AppException ex) {
            handleError(ex);
        }

        // Exception Handling Demonstration Flow
        try {
            log.info("Attempting invalid user creation...");
            userService.createUser(new CreateUserRequest("", "invalid-email"));
        } catch (AppException ex) {
            handleError(ex);
        }
    }

    private static void handleError(AppException ex) {
        ErrorResponse error = new ErrorResponse(ex.getErrorCode(), ex.getMessage());
        log.error("Centralized Error Caught: [{}] - {}", error.errorCode(), error.message());
    }
}