package com.computershop.security;

public class SecurityConstants {

    public static final String SIGN_UP_URL = "/api/v1/auth/**";
    public static final String LOGIN_URL = "/api/v1/auth/login";
    public static final String[] PUBLIC_URLS = {
            "/api/v1/auth/**",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/api-docs/**",
            "/v3/api-docs/**",
            "/h2-console/**"
    };

    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";
}