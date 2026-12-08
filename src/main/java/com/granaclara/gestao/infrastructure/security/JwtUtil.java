package com.granaclara.gestao.infrastructure.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

@Service
public class JwtUtil {

    //Chave secreta usada para assinar e verificar tokens JWT
    private final SecretKey secretKey;
    private final Duration expiration;


    public JwtUtil(@Value("${jwt.secret}") String secret,
                   @Value("${jwt.expiration}") Duration expiration) {
        //Pega a senha secreta definida no .env e decodifica
        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        // Define a expiração
        this.expiration = expiration;
    }

    // Gera um token JWT com o nome de usuario e a validade dele
    public String generateToken(String username) {
        Instant agora = Instant.now();
        return Jwts.builder()
                .subject(username) //Define o nome de usuario com o assunto do token
                .issuedAt(Date.from(agora)) //Define a data e hora de emissão do token
                .expiration(Date.from(agora.plus(expiration))) //Define a duração do token
                .signWith(secretKey) //Assina o token com a chave secreta
                .compact(); //constroi o token JWT
    }

    //Extrai as claims do token JWT (Informações adicionnais do token)
    public Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    //Extrai o nome de usuario do token JWT
    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    //Verifica se o token está expirado
    public boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }

    //Valida o token JWT verificando o nome de usuario e se o token não esta expirado
    public boolean validateToken(String token, String username) {
        final String extractedUsername = extractUsername(token);
        return (extractedUsername.equals(username) && !isTokenExpired(token));
    }
}
