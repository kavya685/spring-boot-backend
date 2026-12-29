package com.kavya.springbootbackend.controller;

import com.kavya.springbootbackend.dto.PostRequest;
import com.kavya.springbootbackend.entity.Post;
import com.kavya.springbootbackend.entity.User;
import com.kavya.springbootbackend.mapper.PostMapper;
import com.kavya.springbootbackend.repository.PostRepository;
import com.kavya.springbootbackend.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/posts")
public class PostController {

    @Autowired
    private PostMapper postMapper;

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/{id}")
    public Post createPost(@PathVariable Long id, @Valid @RequestBody PostRequest request) {
        User user = userRepository.findById(id).orElse(null);
        Post post = postMapper.toPost(request);
        post.setCreatedAt(LocalDateTime.now());
        post.setUser(user);
        return postRepository.save(post);
    }
}
