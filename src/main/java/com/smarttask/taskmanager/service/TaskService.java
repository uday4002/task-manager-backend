package com.smarttask.taskmanager.service;

import com.smarttask.taskmanager.dto.task.TaskRequestDTO;
import com.smarttask.taskmanager.dto.task.TaskResponseDTO;
import com.smarttask.taskmanager.dto.task.UpdateTaskRequestDTO;
import com.smarttask.taskmanager.entity.Task;
import com.smarttask.taskmanager.entity.User;
import com.smarttask.taskmanager.enums.Priority;
import com.smarttask.taskmanager.enums.Status;
import com.smarttask.taskmanager.exception.TaskNotFoundException;
import com.smarttask.taskmanager.exception.UserNotFoundException;
import com.smarttask.taskmanager.mapper.TaskMapper;
import com.smarttask.taskmanager.repository.TaskRepository;
import com.smarttask.taskmanager.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public List<TaskResponseDTO> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        return tasks.stream().map(TaskMapper::toDTO).toList();
    }

    public TaskResponseDTO getTaskById(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(
                () -> new TaskNotFoundException("Task Not Found")
        );
        return TaskMapper.toDTO(task);
    }

    public TaskResponseDTO createTask(TaskRequestDTO request) {
        Task task = TaskMapper.toEntity(request);
        User user = userRepository.findById(request.getUserId()).orElseThrow(
                () -> new UserNotFoundException("User Not Found")
        );
        task.setAssignedUser(user);
        Task savedTask = taskRepository.save(task);
        return TaskMapper.toDTO(savedTask);
    }

    public TaskResponseDTO updateTask(Long id, UpdateTaskRequestDTO request) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task Not Found"));

        if (request.getTitle() != null) {
            existingTask.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            existingTask.setDescription(request.getDescription());
        }
        if (request.getStatus() != null) {
            existingTask.setStatus(request.getStatus());
        }
        if (request.getPriority() != null) {
            existingTask.setPriority(request.getPriority());
        }

        Task updatedTask = taskRepository.save(existingTask);
        return TaskMapper.toDTO(updatedTask);
    }

    public List<TaskResponseDTO> getTasksByUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException("User Not Found");
        }
        List<Task> tasks = taskRepository.findByAssignedUserId(userId);
        return tasks.stream()
                .map(TaskMapper::toDTO)
                .toList();
    }

    public TaskResponseDTO assignTask(Long taskId, Long userId) {
        Task task = taskRepository.findById(taskId).orElseThrow(
                () -> new TaskNotFoundException("Task Not Found")
        );

        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException("User Not Found")
        );

        task.setAssignedUser(user);
        Task updatedTask = taskRepository.save(task);
        return TaskMapper.toDTO(updatedTask);
    }

    public Map<Priority, Long> getTaskCountByPriority() {
        List<Object[]> results = taskRepository.countTasksByPriority();
        Map<Priority, Long> response = new HashMap<>();

        for (Priority priority : Priority.values()) {
            response.put(priority, 0L);
        }

        for (Object[] row : results) {
            Priority priority = (Priority) row[0];
            Long count = (Long) row[1];
            response.put(priority, count);
        }
        return response;
    }

    public Map<Status, Long> getTaskCountByStatus() {
        List<Object[]> results = taskRepository.countTasksByStatus();
        Map<Status, Long> response = new HashMap<>();

        for (Status status : Status.values()) {
            response.put(status, 0L);
        }

        for (Object[] row : results) {
            Status status = (Status) row[0];
            Long count = (Long) row[1];
            response.put(status, count);
        }
        return response;
    }

    public void deleteTask(Long taskId) {
        if(!taskRepository.existsById(taskId)) {
            throw new TaskNotFoundException("Task Not Found");
        }
        taskRepository.deleteById(taskId);
    }
}
