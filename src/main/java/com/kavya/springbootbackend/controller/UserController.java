package com.kavya.springbootbackend.controller;

import com.kavya.springbootbackend.dto.UserRequest;
import com.kavya.springbootbackend.dto.UserResponse;
import com.kavya.springbootbackend.entity.User;
import com.kavya.springbootbackend.exception.ResourceNotFoundException;
import com.kavya.springbootbackend.mapper.UserMapper;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserMapper userMapper;

    @GetMapping("/")
    @Operation(summary = "Home Page", description = "Returns home page")
    public String hello() {
        return "homepage";
    }

    @GetMapping("/exception")
    public void getException() {
        throw new ResourceNotFoundException("not found exception");
    }

    @PostMapping("/")
    public UserResponse createUser(@Valid @RequestBody UserRequest request) {
        User user = userMapper.toUser(request);
        return userMapper.toUserResponse(user);
    }
}
