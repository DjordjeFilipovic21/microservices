package org.example.authservice.mapper;

import org.example.authservice.dto.auth.AuthValidationResponse;
import org.example.authservice.dto.auth.UserResponse;
import org.example.authservice.entity.Role;
import org.example.authservice.entity.User;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
public class UserMapper {

    public AuthValidationResponse toValidationResponse(User user) {
        return AuthValidationResponse.builder()
                .valid(true)
                .userId(user.getId())
                .username(user.getUsername())
                .roles(toRoleNames(user))
                .build();
    }

    public UserResponse toUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .active(user.isActive())
                .createdAt(user.getCreatedAt())
                .roles(toRoleNames(user))
                .build();
    }

    private List<String> toRoleNames(User user) {
        return user.getRoles()
                .stream()
                .map(Role::getName)
                .sorted(Comparator.comparing(Enum::name))
                .map(Enum::name)
                .toList();
    }
}
