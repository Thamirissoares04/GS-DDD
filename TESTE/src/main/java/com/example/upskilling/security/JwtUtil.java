package com.example.upskilling.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.Date;
import java.security.Key;
@Component
public class JwtUtil {
    @Value("${jwt.secret}") private String secret;
    @Value("${jwt.expiration-ms}") private long expirationMs = 86400000;
    private Key getKey(){ return Keys.hmacShaKeyFor(secret.getBytes()); }
    public String generateToken(String username){ Date now = new Date(); Date exp = new Date(now.getTime()+expirationMs); return Jwts.builder().setSubject(username).setIssuedAt(now).setExpiration(exp).signWith(getKey()).compact(); }
    public String extractUsername(String token){ return Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(token).getBody().getSubject(); }
    public boolean validate(String token){ try{ Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(token); return true; }catch(Exception ex){ return false; } }
}
