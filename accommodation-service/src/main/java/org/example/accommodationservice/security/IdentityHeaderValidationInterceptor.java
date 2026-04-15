package org.example.accommodationservice.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.accommodationservice.exception.BadRequestException;
import org.example.accommodationservice.exception.UnauthorizedException;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class IdentityHeaderValidationInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String user = request.getHeader(IdentityHeaders.AUTHENTICATED_USER);
        String role = request.getHeader(IdentityHeaders.USER_ROLE);
        String requestId = request.getHeader(IdentityHeaders.REQUEST_ID);

        if ((hasText(user) && !hasText(role)) || (!hasText(user) && hasText(role))) {
            throw new BadRequestException("Authenticated user and role headers must be provided together.");
        }

        if (user != null && !hasText(user)) {
            throw new BadRequestException("X-Authenticated-User header must not be blank.");
        }

        if (role != null && !hasText(role)) {
            throw new BadRequestException("X-User-Role header must not be blank.");
        }

        if (requestId != null && !hasText(requestId)) {
            throw new BadRequestException("X-Request-Id header must not be blank.");
        }

        if (request.getRequestURI().startsWith("/api/v1/internal/")
                && (!hasText(user) || !hasText(role))) {
            throw new UnauthorizedException("Internal request is missing authenticated user headers.");
        }

        return true;
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}
