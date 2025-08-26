package com.mania.pizzaria.infra.security;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.mania.pizzaria.domain.user.User;

@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    public String generateToken(User user) {
        try{
            Algorithm algorithm = Algorithm.HMAC256(secret);// Use a secure secret key in production
            String token = JWT.create()
                .withIssuer("Pizzaria")
                .withSubject(user.getLogin())
                .withExpiresAt(genExpirationDate())
                .sign(algorithm);  
            return token;
        }catch(JWTCreationException exception) {
            throw new RuntimeException("Error while generating token", exception);  // Handle the exception appropriately  
            // You might want to log the error or rethrow it as a custom exception

        }
    }

    public String validateToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm)
                .withIssuer("Pizzaria")
                .build()
                .verify(token)
                .getSubject();
        }catch(JWTVerificationException exception) {
            return "";

            }
        }


        private Instant genExpirationDate(){
            return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));


        }

    }
    










