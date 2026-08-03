package com.learn.spring_security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.spec.SecretKeySpec;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;

@Service
public class JwtService {

    public static final String JWT_SECRET = "mysecretkeymysecretkeymysecretkey12";

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))
                .addClaims(new HashMap<>())
                .signWith(getSecretKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getSecretKey() {
        return Keys.hmacShaKeyFor(JWT_SECRET.getBytes());
    }

    public Claims  verifySignatureandExtractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSecretKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String ExtractUserName(String token) {
        return verifySignatureandExtractAllClaims(token).getSubject();
    }

    public Date ExtractExpiration(String token) {
        return verifySignatureandExtractAllClaims(token).getExpiration();
    }

    public boolean isTokenExpired(String token) {
        return verifySignatureandExtractAllClaims(token).getExpiration().before(new Date());
    }
}
