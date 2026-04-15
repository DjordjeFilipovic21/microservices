package org.example.accommodationservice.config;

import lombok.RequiredArgsConstructor;
import org.example.accommodationservice.security.IdentityHeaderValidationInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {

    private final IdentityHeaderValidationInterceptor identityHeaderValidationInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(identityHeaderValidationInterceptor)
                .addPathPatterns("/api/v1/**");
    }
}
