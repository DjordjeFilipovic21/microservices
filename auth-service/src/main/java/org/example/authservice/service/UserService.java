package org.example.authservice.service;

import org.example.authservice.dto.auth.UserResponse;
import org.example.authservice.entity.User;
import org.example.authservice.exception.ResourceNotFoundException;
import org.example.authservice.mapper.UserMapper;
import org.example.authservice.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponse getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));

        return userMapper.toUserResponse(user);
    }
}
