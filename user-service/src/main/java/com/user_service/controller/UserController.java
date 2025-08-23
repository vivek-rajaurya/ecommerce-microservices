package com.user_service.controller;

import com.user_service.config.CustomUserDetailsService;
import com.user_service.dto.LoginResponse;
import com.user_service.service.UserService;
import jakarta.ws.rs.QueryParam;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final CustomUserDetailsService customUserDetailsService;

    @PostMapping("/signup")
    public ResponseEntity<String> registerUser(@RequestBody SignupRequest signupRequest) {
        System.out.println("Inside user controller!!");
        return ResponseEntity.ok(userService.registerUser(signupRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(userService.login(loginRequest));
    }

    @GetMapping("/greet")
    public ResponseEntity<String> greet() {
        return ResponseEntity.ok("Hello World!! I am working with authentication.");
    }

    @GetMapping("/detail")
    public UserDetails getUserDetail(@QueryParam("username") String username) {
        return ResponseEntity.ok(customUserDetailsService.loadUserByUsername(username)).getBody();
    }
}
