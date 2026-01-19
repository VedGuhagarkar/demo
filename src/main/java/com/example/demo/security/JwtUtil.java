package com.example.demo.security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil 
{

    private static final String SECRET =
            "myverysecurejwtsecretkeymyverysecurejwtsecretkey";

    private static final long EXPIRATION_TIME = 1000 * 60 * 60;

    private Key getSigningKey() 
    {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    public String generateToken(String username) 
    {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) 
    {
        return extractClaims(token).getSubject();
    }

    public boolean validateToken(String token) 
    {
        try 
        {
            extractClaims(token);
            return true;
        } catch (Exception e) 
        {
            return false;
        }
    }

    private Claims extractClaims(String token) 
    {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
