package com.kavya.springbootbackend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
public class UserRequest {
    @NotBlank
    private String username;

    @NotBlank
    private String password;

    @NotBlank
    private String role;
}
