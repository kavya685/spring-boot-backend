package com.kavya.springbootbackend.controller;

import com.kavya.springbootbackend.dto.UpdateUserRequest;
import com.kavya.springbootbackend.dto.UserRequest;
import com.kavya.springbootbackend.dto.UserResponse;
import com.kavya.springbootbackend.entity.User;
import com.kavya.springbootbackend.mapper.UserMapper;
import com.kavya.springbootbackend.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found with given id"));
        return userMapper.toUserResponse(user);
    }

    @PostMapping("/")
    public UserResponse createUser(@RequestBody @Valid UserRequest request) {
        User user = userMapper.toUser(request);
        User savedUser = userRepository.save(user);
        return userMapper.toUserResponse(savedUser);
    }

    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable Long id, @RequestBody UpdateUserRequest request) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found with given id"));
        if(request.getPassword() != null) {
            user.setPassword(request.getPassword());
        }
        if(request.getRole() != null) {
            user.setRole(request.getRole());
        }
        userRepository.save(user);

        return userMapper.toUserResponse(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found with given id"));
        userRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
