package org.example.accommodationservice.security;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.UUID;

@Component
public class IdentityHeaderPropagationInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            template.header(IdentityHeaders.REQUEST_ID, UUID.randomUUID().toString());
            template.header(IdentityHeaders.AUTHENTICATED_USER, "accommodation-service");
            template.header(IdentityHeaders.USER_ROLE, "SERVICE");
            return;
        }

        HttpServletRequest request = attributes.getRequest();
        template.header(IdentityHeaders.REQUEST_ID, resolveHeader(request, IdentityHeaders.REQUEST_ID, UUID.randomUUID().toString()));
        template.header(IdentityHeaders.AUTHENTICATED_USER, resolveHeader(request, IdentityHeaders.AUTHENTICATED_USER, "accommodation-service"));
        template.header(IdentityHeaders.USER_ROLE, resolveHeader(request, IdentityHeaders.USER_ROLE, "SERVICE"));
    }

    private String resolveHeader(HttpServletRequest request, String headerName, String fallback) {
        String value = request.getHeader(headerName);
        return value != null && !value.isBlank() ? value : fallback;
    }
}
