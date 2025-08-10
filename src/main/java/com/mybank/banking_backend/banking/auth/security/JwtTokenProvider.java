package com.mybank.banking_backend.banking.auth.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JwtTokenProvider {

    private final Key key;
    private final long validityMillis;
    private final String issuer;

    public JwtTokenProvider(
            @Value("${security.jwt.secret}") String jwtSecret,
            @Value("${security.jwt.expiration:3600000}") long validityMillis,
            @Value("${security.jwt.issuer:banking-backend}") String issuer
    ) {
        // For production: use RS256 with KeyPair and store private key securely.
        this.key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
        this.validityMillis = validityMillis;
        this.issuer = issuer;
    }

    public String createToken(String username, List<String> roles, List<String> actions) {
        long now = System.currentTimeMillis();
        Date issuedAt = new Date(now);
        Date expiry = new Date(now + validityMillis);

        JwtBuilder b = Jwts.builder()
                .setSubject(username)
                .setIssuer(issuer)
                .setIssuedAt(issuedAt)
                .setExpiration(expiry)
                .claim("roles", roles)
                .claim("actions", actions)
                .signWith(key, SignatureAlgorithm.HS256);

        return b.compact();
    }

    public boolean validateToken(String token) {
        try {
            Jws<Claims> claims = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return !claims.getBody().getExpiration().before(new Date());
        } catch (JwtException | IllegalArgumentException ex) {
            return false;
        }
    }

    public String getUsername(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build()
                .parseClaimsJws(token).getBody().getSubject();
    }

    public List<String> getActions(String token) {
        Claims c = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
        Object raw = c.get("actions");
        if (raw instanceof List) {
            return ((List<?>) raw).stream().map(Object::toString).collect(Collectors.toList());
        }
        return List.of();
    }

    public List<String> getRoles(String token) {
        Claims c = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
        Object raw = c.get("roles");
        if (raw instanceof List) {
            return ((List<?>) raw).stream().map(Object::toString).collect(Collectors.toList());
        }
        return List.of();
    }
}
