package com.fabian.user_management.service.impl;

import com.fabian.user_management.dto.UserCreateRequest;
import com.fabian.user_management.dto.UserResponse;
import com.fabian.user_management.entity.User;
import com.fabian.user_management.exception.UserNotFoundException;
import com.fabian.user_management.repository.UserRepository;
import com.fabian.user_management.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    @Override
    public UserResponse create(UserCreateRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setActive(true);

        User savedUser = userRepository.save(user);

        return UserResponse.fromEntity(savedUser);
    }

    @Override
    public List<UserResponse> findAll() {
        return userRepository.findAll()
                .stream()
                .map(UserResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse findById(Long id) {
        User user = userRepository.findById(id).orElseThrow(()-> new UserNotFoundException(id));
        return UserResponse.fromEntity(user);
    }

    @Override
    public UserResponse update(Long id, UserCreateRequest request) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(()-> new UserNotFoundException(id));

        existingUser.setName(request.getName());
        existingUser.setEmail(request.getEmail());

        User updateUser = userRepository.save(existingUser);

        return UserResponse.fromEntity(updateUser);
    }

    @Override
    public void delete(Long id) {
        if (!userRepository.existsById(id)){
            throw new UserNotFoundException(id);
        }

        userRepository.deleteById(id);
    }
}
