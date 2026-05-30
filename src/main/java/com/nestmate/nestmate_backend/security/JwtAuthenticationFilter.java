package com.nestmate.nestmate_backend.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter
        extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(
            JwtService jwtService) {

        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String header =
                request.getHeader("Authorization");

        String path = request.getRequestURI();

        if (path.startsWith("/api/auth")
        || path.startsWith("/swagger-ui")
        || path.startsWith("/v3/api-docs")
        || path.equals("/swagger-ui.html")
        || path.startsWith("/api/properties")
        || path.startsWith("/api/flatmates")) {

        filterChain.doFilter(
                request,
                response
        );
        return;
    }

        if (header == null ||
                !header.startsWith("Bearer ")) {

            response.setStatus(401);

            response.getWriter()
                    .write("Missing Token");

            return;
        }

        String token =
                header.substring(7);

        if (!jwtService.isTokenValid(token)) {

            response.setStatus(401);

            response.getWriter()
                    .write("Invalid Token");

            return;
        }

        filterChain.doFilter(
                request,
                response
        );
    }
}