package com.kavya.springbootbackend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
public class UserRequest {
    @NotBlank
    @Schema(description = "correct username required", example = "kavya685")
    private String username;

    @NotBlank
    private String password;

    @NotBlank
    private String role;
}
