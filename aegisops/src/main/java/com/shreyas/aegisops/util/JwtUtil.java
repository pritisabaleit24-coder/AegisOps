package com.shreyas.aegisops.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    // Secret Key
    private final SecretKey SECRET_KEY =
            Keys.hmacShaKeyFor(
                    "mysecretkeymysecretkeymysecretkey12345".getBytes()
            );

    // Token Validity: 24 Hours
    private static final long EXPIRATION_TIME =
            1000 * 60 * 60 * 24;


    // Generate JWT Token
    public String generateToken(String email, String role) {

        Map<String, Object> claims = new HashMap<>();

        // Store role inside JWT
        claims.put("role", role);

        return Jwts.builder()
                .setClaims(claims)
                .subject(email)
                .issuedAt(new Date())
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + EXPIRATION_TIME
                        )
                )
                .signWith(SECRET_KEY)
                .compact();
    }


    // Extract all claims from JWT
    private Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }


    // Extract email/username from JWT
    public String extractUsername(String token) {

        return extractAllClaims(token)
                .getSubject();
    }


    // Extract role from JWT
    public String extractRole(String token) {

        return extractAllClaims(token)
                .get("role", String.class);
    }


    // Extract expiration time
    public Date extractExpiration(String token) {

        return extractAllClaims(token)
                .getExpiration();
    }


    // Check whether token is expired
    public boolean isTokenExpired(String token) {

        return extractExpiration(token)
                .before(new Date());
    }


    // Validate JWT
    public boolean validateToken(String token, String email) {

        String username = extractUsername(token);

        return username.equals(email)
                && !isTokenExpired(token);
    }
}