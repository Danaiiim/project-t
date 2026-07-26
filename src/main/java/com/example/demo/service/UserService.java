package com.example.demo.service;

import com.example.demo.dto.UserCreateDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.entity.User;
import com.example.demo.entity.UserRole;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Transactional(readOnly = true)
public class UserService {

    UserCrudService userCrudService;

    @Transactional
    public UserResponseDto createUser(UserCreateDto dto) {
        User user = User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())

                .role(UserRole.valueOf(dto.getRole().toUpperCase()))
                .build();

        User savedUser = userCrudService.save(user);
        return mapToResponseDto(savedUser);
    }

    public UserResponseDto getUserById(Long id) {
        User user = userCrudService.findById(id);
        return mapToResponseDto(user);
    }

    public List<UserResponseDto> getAllUsers() {
        return userCrudService.findAll().stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Transactional
    public void deleteUser(Long id) {
        userCrudService.deleteById(id);
    }

    private UserResponseDto mapToResponseDto(User user) {
        UserResponseDto response = new UserResponseDto();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());


        if (user.getRole() != null) {
            response.setRole(user.getRole().name());
        }

        response.setIsActive(user.getIsActive());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());
        return response;
    }
}