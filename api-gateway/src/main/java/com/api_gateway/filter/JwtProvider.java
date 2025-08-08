package com.api_gateway.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

@Component
public class JwtProvider {
    private final String jwtSecret = "f7c9f8a23b4e5d6a7c8b9e0d1f2a3c4b"; // Use same key as in Auth service

    // Extract username from JWT
    public String getUsernameFromToken(String token) {
        return getClaims(token).getSubject();
    }

    // Validate JWT token
    public boolean validateToken(String token) {
        try {
            getClaims(token); // Will throw if invalid
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Claims getClaims(String token) {
        return Jwts.parser()
                .setSigningKey(jwtSecret.getBytes())
                .parseClaimsJws(token)
                .getBody();
    }
}
