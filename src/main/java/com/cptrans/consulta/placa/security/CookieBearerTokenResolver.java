package com.cptrans.consulta.placa.security;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.server.resource.web.BearerTokenResolver;
import org.springframework.stereotype.Component;

@Component
public class CookieBearerTokenResolver implements BearerTokenResolver {

    @Value("${app.jwt.cookie.name}")
    private String cookieName;

    @Override
    public String resolve(HttpServletRequest request) {

        String authHeader =
                request.getHeader("Authorization");

        if (
            authHeader != null &&
            authHeader.startsWith("Bearer ")
        ) {
            return authHeader.substring(7);
        }

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {

            for (Cookie cookie : cookies) {

                if (this.cookieName.equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }

        return null;
    }
}