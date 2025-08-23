package com.user_service.service;

import com.user_service.controller.LoginRequest;
import com.user_service.controller.SignupRequest;
import com.user_service.dto.LoginResponse;
import com.user_service.entity.Role;
import com.user_service.entity.RoleType;
import com.user_service.entity.User;
import com.user_service.repository.RoleRepository;
import com.user_service.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public String registerUser(SignupRequest request) {
        if (userRepository.existsByName(request.getUsername())) {
            throw new IllegalArgumentException("UserName is already present!");
        } else if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("EmailId exists in the system!");
        }

        User newUser = new User();
        newUser.setEmail(request.getEmail());
        newUser.setName(request.getUsername());
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        Set<Role> userRoles = new HashSet<>();
        Set<String> roles = request.getRoles();
        for(String role: roles){
            if(roleRepository.existsByName(RoleType.valueOf(role))){
                userRoles.add(roleRepository.findByName(RoleType.valueOf(role)).orElseThrow(() -> new RuntimeException("Role does not exits")));
            }
        }
        newUser.setRoles(userRoles);
        userRepository.save(newUser);
        return "User successfully signed up!";
    }

    public LoginResponse login(LoginRequest loginRequest) {
         Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

         UserDetails user = (UserDetails) auth.getPrincipal();
         List<String> roles = user.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
        return new LoginResponse(user.getUsername(),roles);
    }
}

