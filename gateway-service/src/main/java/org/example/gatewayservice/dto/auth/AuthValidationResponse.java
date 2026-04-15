package org.example.gatewayservice.dto.auth;

import java.util.List;

public record AuthValidationResponse(
        boolean valid,
        Long userId,
        String username,
        List<String> roles
) {
}
