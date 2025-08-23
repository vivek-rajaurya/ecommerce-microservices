package com.auth_service.service;


import com.auth_service.config.JwtProvider;
//import com.auth_service.config.UserServiceClient;
import com.auth_service.config.RestTemplateProvider;
import com.auth_service.dto.JwtResponse;
import com.auth_service.dto.LoginRequest;
import com.auth_service.dto.LoginResponse;
import com.auth_service.dto.SignupRequest;
//import com.auth_service.repository.RoleRepository;
//import com.auth_service.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.security.core.userdetails.User;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtProvider jwtProvider;
    private final RestTemplateProvider restTemplateProvider;
//    private final UserServiceClient userServiceClient;

    private final WebClient webClient;

    @Transactional
    public String registerUser(SignupRequest request) {
        System.out.println("Inside Auth Service!!!!");
        restTemplateProvider.registerUser(request);
        return "V1 User registered successfully by Rest client!!!!";
    }

    public JwtResponse loginUser(LoginRequest request) {
        LoginResponse response = restTemplateProvider.login(request).getBody();
        List<SimpleGrantedAuthority> authorities =  response.getRoles().stream().map(SimpleGrantedAuthority::new).toList();
        User userPrincipal = new User(
                response.getUsername(),
                "", // password not needed
                authorities
        );
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userPrincipal, null, new ArrayList<GrantedAuthority>(authorities));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtProvider.generateToken(authentication);
        return new JwtResponse(jwt, response.getUsername(), response.getRoles());
    }
}
