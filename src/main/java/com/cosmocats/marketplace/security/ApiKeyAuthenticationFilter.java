package com.cosmocats.marketplace.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

public class ApiKeyAuthenticationFilter extends OncePerRequestFilter {

    private final String headerName;
    private final String validApiKey;

    public ApiKeyAuthenticationFilter(String headerName, String validApiKey) {
        this.headerName = headerName;
        this.validApiKey = validApiKey;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
                
        String apiKey = request.getHeader(headerName);

        if (validApiKey.equals(apiKey)) {
            var authentication = new UsernamePasswordAuthenticationToken(
                    "CosmoUser", 
                    null, 
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_COSMO_USER"))
            );
            
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }

        filterChain.doFilter(request, response);
    }
}