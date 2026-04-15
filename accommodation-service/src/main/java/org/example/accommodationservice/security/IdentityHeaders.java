package org.example.accommodationservice.security;

public final class IdentityHeaders {

    public static final String REQUEST_ID = "X-Request-Id";
    public static final String AUTHENTICATED_USER = "X-Authenticated-User";
    public static final String USER_ROLE = "X-User-Role";

    private IdentityHeaders() {
    }
}
