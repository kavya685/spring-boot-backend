package com.kavya.springbootbackend.mapper;

import com.kavya.springbootbackend.dto.UserRequest;
import com.kavya.springbootbackend.dto.UserResponse;
import com.kavya.springbootbackend.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING) //converts to spring bean
public interface UserMapper {
    User toUser(UserRequest request);
    UserResponse toUserResponse(User user);
}
