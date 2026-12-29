package com.kavya.springbootbackend.controller;

import com.kavya.springbootbackend.dto.TagRequest;
import com.kavya.springbootbackend.entity.Post;
import com.kavya.springbootbackend.entity.Tag;
import com.kavya.springbootbackend.repository.PostRepository;
import com.kavya.springbootbackend.repository.TagRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tags")
@Slf4j
public class TagController {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private TagRepository tagRepository;

    @PostMapping("/{id}")
    public Post addTagToPost(@PathVariable Long id, @RequestBody TagRequest request) {
        log.info("Adding tags {} to post id: {}", request.getName(), id);
        Post post = postRepository.findById(id).orElseThrow(() -> {
            log.warn("Cannot add tags; post not found with id: {}", id);
            return new IllegalArgumentException("post not found with given id");
        });
        List<String> tags = request.getName();
        for(String tagName : tags) {
            Tag tag = tagRepository.findByName(tagName).orElseGet(() -> {
                log.debug("Creating new tag with name: {}", tagName);
                Tag newTag = new Tag();
                newTag.setName(tagName);
                return tagRepository.save(newTag);
            });
            post.getTags().add(tag);
        }
        Post savedPost = postRepository.save(post);
        log.info("Added {} tag(s) to post id: {}", tags.size(), id);
        return savedPost;
    }
}
