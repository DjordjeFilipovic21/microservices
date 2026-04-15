package org.example.gatewayservice.security;

public final class GatewayHeaders {

    public static final String API_KEY = "X-API-KEY";
    public static final String REQUEST_ID = "X-Request-Id";
    public static final String AUTHENTICATED_USER = "X-Authenticated-User";
    public static final String AUTHENTICATED_USER_ID = "X-Authenticated-User-Id";
    public static final String USER_ROLE = "X-User-Role";
    public static final String GATEWAY_PROCESSING_TIME_MS = "X-Gateway-Processing-Time-Ms";
    public static final String ECO_SERVICE_STATUS = "X-Eco-Service-Status";

    private GatewayHeaders() {
    }
}
