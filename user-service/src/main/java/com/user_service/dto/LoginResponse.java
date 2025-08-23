package com.user_service.dto;

import lombok.Data;

import java.util.List;


@Data
public class LoginResponse {
    private String username;
    private String password;
    private String email;
    private List<String> roles;

    public LoginResponse(String username, List<String> roles) {
        this.username = username;
        this.roles = roles;
    }
}
