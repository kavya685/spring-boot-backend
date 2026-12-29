package com.kavya.springbootbackend.controller;

import com.kavya.springbootbackend.dto.UpdateUserRequest;
import com.kavya.springbootbackend.dto.UserRequest;
import com.kavya.springbootbackend.dto.UserResponse;
import com.kavya.springbootbackend.entity.User;
import com.kavya.springbootbackend.mapper.UserMapper;
import com.kavya.springbootbackend.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@Slf4j
public class UserController {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<User> getAllUsers() {
        log.info("Fetching all users");
        List<User> users = userRepository.findAll();
        log.debug("Retrieved {} user(s)", users.size());
        return users;
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable Long id) {
        log.debug("Fetching user with id: {}", id);
        User user = userRepository.findById(id).orElse(null);
        if(user == null) {
            log.warn("User not found with id: {}", id);
            throw new IllegalArgumentException("user not found with id: "+ id);
        }
        return userMapper.toUserResponse(user);
    }

    @PostMapping("/")
    public UserResponse createUser(@RequestBody @Valid UserRequest request) {
        log.info("Creating user with username: {}, role: {}", request.getUsername(), request.getRole());
        User user = userMapper.toUser(request);
        User savedUser = userRepository.save(user);
        log.info("Created user with id: {}", savedUser.getId());
        return userMapper.toUserResponse(savedUser);
    }

    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable Long id, @RequestBody UpdateUserRequest request) {
        log.info("Updating user with id: {}", id);
        User user = userRepository.findById(id).orElseThrow(() -> {
            log.warn("Cannot update; user not found with id: {}", id);
            return new IllegalArgumentException("User not found with given id");
        });
        if(request.getPassword() != null) {
            log.debug("Updating password for user id: {}", id);
            user.setPassword(request.getPassword());
        }
        if(request.getRole() != null) {
            log.debug("Updating role to '{}' for user id: {}", request.getRole(), id);
            user.setRole(request.getRole());
        }
        userRepository.save(user);
        log.info("Updated user with id: {}", id);

        return userMapper.toUserResponse(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        log.info("Deleting user with id: {}", id);
        userRepository.findById(id).orElseThrow(() -> {
            log.warn("Cannot delete; user not found with id: {}", id);
            return new IllegalArgumentException("User not found with given id");
        });
        userRepository.deleteById(id);
        log.info("Deleted user with id: {}", id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
