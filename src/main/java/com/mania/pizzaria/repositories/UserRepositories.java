package com.mania.pizzaria.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import com.mania.pizzaria.domain.user.User;



public interface UserRepositories extends JpaRepository<User, String> {
    UserDetails findByLogin(String login);
 
}
