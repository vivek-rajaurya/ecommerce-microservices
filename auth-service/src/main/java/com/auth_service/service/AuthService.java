package com.auth_service.service;


import com.auth_service.config.JwtProvider;
import com.auth_service.dto.JwtResponse;
import com.auth_service.dto.LoginRequest;
import com.auth_service.dto.SignupRequest;
import com.auth_service.entity.Role;
import com.auth_service.entity.User;
import com.auth_service.enums.RoleType;
import com.auth_service.repository.RoleRepository;
import com.auth_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    public String registerUser(SignupRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            return "Username is already taken!";
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email is already in use!";
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        Set<String> strRoles = request.getRoles();
        Set<Role> roles = new HashSet<>();

        if (strRoles == null || strRoles.isEmpty()) {
            Role userRole = roleRepository.findByName(RoleType.ROLE_USER)
                    .orElseThrow(() -> new RuntimeException("Error: Role USER is not found."));
            roles.add(userRole);
        } else {
            for (String role : strRoles) {
                RoleType roleType = RoleType.valueOf(role.toUpperCase());
                Role dbRole = roleRepository.findByName(roleType)
                        .orElseThrow(() -> new RuntimeException("Error: Role not found."));
                roles.add(dbRole);
            }
        }

        user.setRoles(roles);
        userRepository.save(user);

        return "User registered successfully!";
    }

    public JwtResponse loginUser(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = jwtProvider.generateToken(authentication);

        org.springframework.security.core.userdetails.User userDetails =
                (org.springframework.security.core.userdetails.User) authentication.getPrincipal();

        List<String> roles = userDetails.getAuthorities()
                .stream()
                .map(item -> item.getAuthority())
                .collect(Collectors.toList());

        return new JwtResponse(jwt, request.getUsername(), roles);
    }
}
