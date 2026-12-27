package com.kavya.springbootbackend.dto;

import lombok.Data;

@Data
public class UserPatchRequest {
    private String password;
    private String role;
}
