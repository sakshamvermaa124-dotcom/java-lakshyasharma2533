package com.app.service;

import com.app.dto.CreateUserRequest;
import com.app.dto.UserResponse;

public interface UserService {
    UserResponse createUser(CreateUserRequest request);
    UserResponse getUserById(String id);
}