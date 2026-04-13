package org.example.authservice.service;

import org.example.authservice.dto.auth.AuthValidationResponse;
import org.example.authservice.entity.User;
import org.example.authservice.exception.UnauthorizedException;
import org.example.authservice.mapper.UserMapper;
import org.example.authservice.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final ApiKeyHashService apiKeyHashService;
    private final UserMapper userMapper;

    public AuthService(UserRepository userRepository,
                       ApiKeyHashService apiKeyHashService,
                       UserMapper userMapper) {
        this.userRepository = userRepository;
        this.apiKeyHashService = apiKeyHashService;
        this.userMapper = userMapper;
    }

    public AuthValidationResponse validateApiKey(String rawApiKey) {
        if (!StringUtils.hasText(rawApiKey)) {
            throw new UnauthorizedException("Missing X-API-KEY header");
        }

        String apiKeyHash = apiKeyHashService.hash(rawApiKey.trim());
        User user = userRepository.findByApiKeyHashAndActiveTrue(apiKeyHash)
                .orElseThrow(() -> new UnauthorizedException("Invalid API key"));

        return userMapper.toValidationResponse(user);
    }
}
