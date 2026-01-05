package com.fabian.user_management.service;

import com.fabian.user_management.dto.UserCreateRequest;
import com.fabian.user_management.dto.UserResponse;
import com.fabian.user_management.entity.User;

import java.util.List;

public interface UserService {

    UserResponse create(UserCreateRequest request);

    List<UserResponse> findAll();

    UserResponse findById(Long id);

    UserResponse update(Long id, UserCreateRequest request);

    void delete(Long id);
}
