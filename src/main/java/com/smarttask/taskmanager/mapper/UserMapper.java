package com.smarttask.taskmanager.mapper;

import com.smarttask.taskmanager.dto.user.UserRequestDTO;
import com.smarttask.taskmanager.dto.user.UserResponseDTO;
import com.smarttask.taskmanager.entity.User;

public class UserMapper {
    public static UserResponseDTO toDTO(User user) {
        UserResponseDTO dto = new UserResponseDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }

    public static User toEntity(UserRequestDTO request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        return user;
    }
}