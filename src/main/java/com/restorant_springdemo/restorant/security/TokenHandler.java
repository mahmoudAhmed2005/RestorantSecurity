package com.restorant_springdemo.restorant.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Duration;
import java.util.Date;

@Component
public class TokenHandler {

    private Key key;

    private Duration duration;

    private JwtParser jwtParser;

    public TokenHandler(
            @Value("${token.secret}") String secret,
            @Value("${token.time}") Duration duration) {

        this.duration = duration;

        this.key = Keys.hmacShaKeyFor(
                secret.getBytes(StandardCharsets.UTF_8)
        );

        this.jwtParser = Jwts.parserBuilder()
                .setSigningKey(key)
                .build();

    }

    public String generateToken(String username) {

        Date now = new Date();

        Date expirationDate = createExpirationDate(now);

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expirationDate)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();

    }

    public String validateToken(String token) {

        try {

            Claims claims = jwtParser
                    .parseClaimsJws(token)
                    .getBody();

            String username = claims.getSubject();

            Date expirationDate = claims.getExpiration();

            Date issuedDate = claims.getIssuedAt();

            if (username == null || username.isBlank()) {

                return null;

            }

            if (expirationDate == null || issuedDate == null) {

                return null;

            }

            if (!expirationDate.after(new Date())
                    || !issuedDate.before(expirationDate)) {

                return null;

            }

            return username;

        } catch (JwtException | IllegalArgumentException e) {

            return null;

        }

    }

    private Date createExpirationDate(Date date) {

        return Date.from(
                date.toInstant().plus(duration)
        );

    }

}