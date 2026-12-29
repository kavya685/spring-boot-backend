package com.kavya.springbootbackend.controller;

import com.kavya.springbootbackend.dto.TagRequest;
import com.kavya.springbootbackend.entity.Post;
import com.kavya.springbootbackend.entity.Tag;
import com.kavya.springbootbackend.repository.PostRepository;
import com.kavya.springbootbackend.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tags")
public class TagController {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private TagRepository tagRepository;

    @PostMapping("/{id}")
    public Post addTagToPost(@PathVariable Long id, @RequestBody TagRequest request) {
        Post post = postRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("post not found with given id"));
        List<String> tags = request.getName();
        for(String tagName : tags) {
            Tag tag = tagRepository.findByName(tagName).orElseGet(() -> {
               Tag newTag = new Tag();
               newTag.setName(tagName);
               return tagRepository.save(newTag);
            });
            post.getTags().add(tag);
        }
        return postRepository.save(post);
    }
}
