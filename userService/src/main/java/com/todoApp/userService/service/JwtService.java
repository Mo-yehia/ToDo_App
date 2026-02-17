package com.todoApp.userService.service;

import com.todoApp.userService.entity.UserEntity;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Service
public class JwtService {

    private final Key secretKey;
    private final long expirationTime;


    public JwtService(
            @Value("${jwt.secretKey}") String secret,
            @Value("${jwt.expirationTime}") long expiration
    ) {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationTime = expiration;
    }

public String createToken(UserEntity user, Map<String, Object> extraClaims) {

    return Jwts.builder()
            .setClaims(extraClaims)
            .setSubject(user.getId().toString())   // ✅ userId
            .claim("username", user.getUsername()) // optional
            .claim("role", user.getRole())         // لو عندك roles
            .setIssuedAt(new Date(System.currentTimeMillis()))
            .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
            .signWith(secretKey, SignatureAlgorithm.HS256)
            .compact();
}


    private Claims parseJwtClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }


    public Claims resolveClaims(String token) {
        return parseJwtClaims(token);
    }

    public String extractUsername(String token) {
        return resolveClaims(token).get("username", String.class);
    }
    public String extractUserId(String token) {
        return resolveClaims(token).getSubject();
    }


    public boolean isTokenExpired(Date expirationDate) {
        return expirationDate.before(new Date());
    }

    public boolean isTokenValid(String accessToken , UserDetails userDetails) {
        String username = userDetails.getUsername();
        Claims claims = parseJwtClaims(accessToken);
        return username.equals(claims.get("username", String.class)) && !isTokenExpired(claims.getExpiration());
    }


    @SuppressWarnings("unchecked")
    private List<String> getRoles(Claims claims) {
        return (List<String>) claims.get("role");
    }

}
