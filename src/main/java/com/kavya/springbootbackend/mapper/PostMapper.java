package com.kavya.springbootbackend.mapper;

import com.kavya.springbootbackend.dto.PostRequest;
import com.kavya.springbootbackend.entity.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PostMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "user", ignore = true)
    Post toPost(PostRequest request);
}
