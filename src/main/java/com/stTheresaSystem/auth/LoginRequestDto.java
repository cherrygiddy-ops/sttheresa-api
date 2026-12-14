package com.stTheresaSystem.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequestDto {

    @NotBlank(message = "username required")
    private String username;

    @NotBlank(message = "password required")
    private String password;
}