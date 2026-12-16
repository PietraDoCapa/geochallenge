package com.geochallenge.geochallenge.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Base64;

@Service
public class JwtService {

    private final SecretKey secretKey;

    private final long tempoExpiracao = 604800000;

    public JwtService(@Value("${jwt.secret}") String segredo) {
        byte[] chave = Base64.getDecoder().decode(segredo);
        this.secretKey = Keys.hmacShaKeyFor(chave);
    }

    public String gerarToken(String email) {

        Date agora = new Date();
        Date expiracao = new Date(agora.getTime() + tempoExpiracao);

        return Jwts.builder()
                .subject(email)
                .issuedAt(agora)
                .expiration(expiracao)
                .signWith(secretKey)
                .compact();
    }

    public String extrairEmail(String token) {

        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean validarToken(String token) {

        try {
            extrairEmail(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}