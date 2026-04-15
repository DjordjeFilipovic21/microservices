package org.example.gatewayservice.exception;

public final class GatewayAuthException {

    private GatewayAuthException() {
    }

    public static boolean isKnownAuthException(Throwable throwable) {
        return throwable instanceof InvalidApiKeyException
                || throwable instanceof AuthServiceUnavailableException;
    }
}
