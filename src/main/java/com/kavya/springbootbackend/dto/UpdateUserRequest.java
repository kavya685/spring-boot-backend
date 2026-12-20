package com.kavya.springbootbackend.dto;

import lombok.Data;

@Data
public class UpdateUserRequest {
    private String password;
    private String role;
}
