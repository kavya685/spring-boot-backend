package com.kavya.springbootbackend.controller;

import com.kavya.springbootbackend.dto.PostRequest;
import com.kavya.springbootbackend.entity.Post;
import com.kavya.springbootbackend.entity.User;
import com.kavya.springbootbackend.mapper.PostMapper;
import com.kavya.springbootbackend.repository.PostRepository;
import com.kavya.springbootbackend.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/posts")
@Slf4j
public class PostController {

    @Autowired
    private PostMapper postMapper;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/{id}")
    public Post createPost(@PathVariable Long id, @Valid @RequestBody PostRequest request) {
        log.info("Creating post '{}' for user id: {}", request.getTitle(), id);
        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            log.warn("User not found with id: {}; creating post without associated user", id);
        }
        Post post = postMapper.toPost(request);
        post.setCreatedAt(LocalDateTime.now());
        post.setUser(user);
        Post savedPost = postRepository.save(post);
        log.info("Created post with id: {} for user id: {}", savedPost.getId(), id);
        return savedPost;
    }
}
