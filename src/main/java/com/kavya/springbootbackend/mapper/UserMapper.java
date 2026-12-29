package com.kavya.springbootbackend.mapper;

import com.kavya.springbootbackend.dto.UserRequest;
import com.kavya.springbootbackend.dto.UserResponse;
import com.kavya.springbootbackend.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING) //converts to spring bean
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "posts", ignore = true)
    User toUser(UserRequest request);
    UserResponse toUserResponse(User user);
}
