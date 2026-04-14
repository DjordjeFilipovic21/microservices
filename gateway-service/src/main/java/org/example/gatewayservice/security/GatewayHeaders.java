package org.example.gatewayservice.security;

public final class GatewayHeaders {

    public static final String API_KEY = "X-API-KEY";
    public static final String AUTHENTICATED_USER = "X-Authenticated-User";
    public static final String AUTHENTICATED_USER_ID = "X-Authenticated-User-Id";
    public static final String USER_ROLES = "X-User-Roles";

    private GatewayHeaders() {
    }
}
