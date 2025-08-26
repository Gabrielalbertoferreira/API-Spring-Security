package com.mania.pizzaria.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mania.pizzaria.domain.user.AuthenticationDTO;
import com.mania.pizzaria.domain.user.LoginResponseDTO;
import com.mania.pizzaria.domain.user.RegisterDTO;
import com.mania.pizzaria.domain.user.User;
import com.mania.pizzaria.infra.security.TokenService;
import com.mania.pizzaria.repositories.UserRepositories;

import ch.qos.logback.core.subst.Token;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserRepositories repository;
    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody @Valid AuthenticationDTO data){
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.login(), data.password());
        var auth = this.authenticationManager.authenticate(usernamePassword);


        var token = tokenService.generateToken((User) auth.getPrincipal());

        return ResponseEntity.ok(new LoginResponseDTO(token)); // Assuming you want to return an empty response on successful authentication


    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid RegisterDTO data) {
        if (this.repository.findByLogin(data.login()) != null) return ResponseEntity.badRequest().body("User already exists");
        
        
        String encryptedPassword = new BCryptPasswordEncoder().encode(data.password()); //se utiliza o BCryptPasswordEncoder para codificar a senha
        // Cria um novo usuário com os dados fornecidos
        // e a senha criptografada      
        User newUser = new User(data.login(), encryptedPassword, data.role());

        this.repository.save(newUser);

        return ResponseEntity.ok().build();
    
    }





}
