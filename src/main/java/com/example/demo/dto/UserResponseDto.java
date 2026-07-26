package com.example.demo.dto;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.OffsetDateTime;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponseDto {

    Long id;
    String username;
    String email;
    String role;
    Boolean isActive;
    OffsetDateTime createdAt;
    OffsetDateTime updatedAt;
}