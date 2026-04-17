package com.smarttask.taskmanager.mapper;

import com.smarttask.taskmanager.dto.task.TaskRequestDTO;
import com.smarttask.taskmanager.dto.task.TaskResponseDTO;
import com.smarttask.taskmanager.dto.user.PartialUserResponseDTO;
import com.smarttask.taskmanager.entity.Task;
import com.smarttask.taskmanager.entity.User;

public class TaskMapper {
    public static TaskResponseDTO toDTO(Task task) {
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setPriority(task.getPriority());
        dto.setStatus(task.getStatus());
        dto.setCreatedAt(task.getCreatedAt());

        User user = task.getAssignedUser();
        if (user != null) {
            PartialUserResponseDTO userDto = new PartialUserResponseDTO();
            userDto.setId(user.getId());
            userDto.setName(user.getName());
            dto.setUser(userDto);
        }
        return dto;
    }

    public static Task toEntity(TaskRequestDTO dto) {
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setPriority(dto.getPriority());
        task.setStatus(dto.getStatus());
        return task;
    }
}
