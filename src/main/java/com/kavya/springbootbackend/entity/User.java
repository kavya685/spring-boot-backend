package com.kavya.springbootbackend.entity;

import com.fasterxml.jackson.annotation.JsonTypeId;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class User {
    @Id
    @GeneratedValue()
    Long id;

    @NotBlank
    String username;

    @NotBlank
    String password;

    @NotBlank
    String role;
}
