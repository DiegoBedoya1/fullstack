package com.example.fullstack.Domain.Service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@Service
public class JWTService {

    private static final String SECRET_KEY = "xQK9hKcwqJINMPgJsu478EWHpvoesMaEWd4JqehBWvKC3WPIY36X2krfZ2tyDJib";
    private static final long TOKEN_EXPIRATION = 1000 * 60 * 60 * 24;
    private static final long REFRESH_TOKEN = 1000 * 60 * 60 * 24 * 7;


    public String generateToken(UserDetails userDetails){
        Map<String,Object> claims = Map.of("authorities", userDetails.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList()
        );
        return generateToken(claims,userDetails.getUsername());

    }
    public String generateToken(Map<String, Object> claims, String subject){
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + TOKEN_EXPIRATION))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getSignInKey(){
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private Claims getAllClaims(String token){
        try{
            return Jwts.parser()
                    .setSigningKey(getSignInKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch(ExpiredJwtException e) {
            return e.getClaims();
        } catch(UnsupportedJwtException | MalformedJwtException | io.jsonwebtoken.security.SignatureException | IllegalArgumentException e){
            throw new RuntimeException("Invalid JWT token or mal formed",e);
        }
    }

    private <T> T getClaim(String token, Function<Claims,T> claimsMapper){
        Claims claims = getAllClaims(token);
        return claimsMapper.apply(claims);
    }

    public String getUsername(String token){
        return getClaim(token, Claims::getSubject);
    }

    public Date getExpirationDate(String token){
        return getClaim(token,Claims::getExpiration);
    }

    public boolean isTokenExpired(String token){
        return getExpirationDate(token).before(new Date());
    }

    public boolean canTokenBeRenewed(String token){
        return getExpirationDate(token).after(new Date(System.currentTimeMillis() + REFRESH_TOKEN));
    }

    public String renewToken(String token, UserDetails userDetails){
        if(!canTokenBeRenewed(token)){
            throw new RuntimeException("Token cannot be renewed");
        }
        return generateToken(userDetails);
    }

    public List<String> getAuthorities(String token) {
        return getClaim(token, claims ->
                claims.get("authorities", List.class)
        );
    }
}
