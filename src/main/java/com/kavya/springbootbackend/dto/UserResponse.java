package com.kavya.springbootbackend.dto;

import lombok.Data;

@Data
public class UserResponse {
    Long id;
    String username;
    String role;
}
