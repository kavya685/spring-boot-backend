package com.kavya.springbootbackend.controller;

import com.kavya.springbootbackend.dto.UserRequest;
import com.kavya.springbootbackend.dto.UserResponse;
import com.kavya.springbootbackend.entity.User;
import com.kavya.springbootbackend.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserMapper userMapper;

    @GetMapping("/")
    public String hello() {
        return "homepage";
    }

    @PostMapping("/")
    public UserResponse createUser(@RequestBody UserRequest request) {
        User user = userMapper.toUser(request);
        return userMapper.toUserResponse(user);
    }
}
