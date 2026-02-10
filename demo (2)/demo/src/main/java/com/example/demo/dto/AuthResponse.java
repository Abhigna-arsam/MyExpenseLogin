package com.example.demo.dto;

import lombok.Getter;

@Getter
public class AuthResponse {

    private final String token;

    public AuthResponse(String token) {
        this.token = token;
    }

//    public String getToken() {
//        return token;
//    }
}