package com.shawarma.models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor

public class LoginRequest {
    private final String username;
    private final String password;
}
