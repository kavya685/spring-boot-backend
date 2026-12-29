package com.kavya.springbootbackend.dto;

import lombok.Data;

import java.util.List;

@Data
public class TagRequest {
    private List<String> name;
}
