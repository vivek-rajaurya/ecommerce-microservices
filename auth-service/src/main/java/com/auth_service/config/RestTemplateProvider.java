package com.auth_service.config;

import com.auth_service.dto.LoginRequest;
import com.auth_service.dto.LoginResponse;
import com.auth_service.dto.SignupRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RestTemplateProvider {

    @Autowired
    private final RestTemplate rest;

    public RestTemplateProvider(RestTemplate rest) {
        this.rest = rest;
    }

    public void registerUser(SignupRequest request) {
        rest.postForEntity("http://user-service/user/signup", request, String.class);
    }

    public ResponseEntity<LoginResponse> login(LoginRequest loginRequest) {
        return rest.postForEntity("http://user-service/user/login",  loginRequest, LoginResponse.class);
    }
}
