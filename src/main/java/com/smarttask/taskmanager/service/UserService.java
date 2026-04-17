package com.smarttask.taskmanager.service;

import com.smarttask.taskmanager.dto.user.UpdateUserRequestDTO;
import com.smarttask.taskmanager.dto.user.UserRequestDTO;
import com.smarttask.taskmanager.dto.user.UserResponseDTO;
import com.smarttask.taskmanager.entity.User;
import com.smarttask.taskmanager.exception.EmailAlreadyExistsException;
import com.smarttask.taskmanager.exception.UserNotFoundException;
import com.smarttask.taskmanager.mapper.UserMapper;
import com.smarttask.taskmanager.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponseDTO> getAllUsers() {
        List<User> users = userRepository.findAll();

        return users.stream().map(UserMapper::toDTO).toList();
    }

    public UserResponseDTO getUserById(Long id) {
        User savedUser = userRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException("User Not Found")
        );
        return UserMapper.toDTO(savedUser);
    }

    public UserResponseDTO createUser(UserRequestDTO request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email Already Exists");
        }
        User user = UserMapper.toEntity(request);
        User savedUser = userRepository.save(user);
        return UserMapper.toDTO(savedUser);
    }

    public UserResponseDTO updateUser(Long id, UpdateUserRequestDTO request) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User Not Found"));

        if (request.getName() != null) {
            existingUser.setName(request.getName());
        }

        if (request.getEmail() != null) {
            if (!existingUser.getEmail().equals(request.getEmail()) &&
                    userRepository.existsByEmail(request.getEmail())) {
                throw new EmailAlreadyExistsException("Email Already Exists");
            }
            existingUser.setEmail(request.getEmail());
        }

        User updatedUser = userRepository.save(existingUser);
        return UserMapper.toDTO(updatedUser);
    }

    public void deleteUser(Long id) {
        User existingUser = userRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException("User Not Found")
        );
        userRepository.delete(existingUser);
    }
}
