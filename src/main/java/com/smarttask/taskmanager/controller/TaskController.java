package com.smarttask.taskmanager.controller;

import com.smarttask.taskmanager.dto.task.TaskRequestDTO;
import com.smarttask.taskmanager.dto.task.TaskResponseDTO;
import com.smarttask.taskmanager.dto.task.UpdateTaskRequestDTO;
import com.smarttask.taskmanager.enums.Priority;
import com.smarttask.taskmanager.enums.Status;
import com.smarttask.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<TaskResponseDTO> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public TaskResponseDTO getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponseDTO createTask(@Valid @RequestBody TaskRequestDTO taskRequestDTO) {
        return taskService.createTask(taskRequestDTO);
    }

    @PutMapping("/{id}")
    public TaskResponseDTO updateTask(@PathVariable Long id, @Valid @RequestBody UpdateTaskRequestDTO taskRequestDTO) {
        return  taskService.updateTask(id, taskRequestDTO);
    }

    @PutMapping("/{taskId}/assign/{userId}")
    public TaskResponseDTO assignTask(@PathVariable Long taskId, @PathVariable Long userId) {
        return taskService.assignTask(taskId, userId);
    }

    @GetMapping("/users/{userId}/tasks")
    public List<TaskResponseDTO> getTasksByUser(@PathVariable Long userId) {
        return taskService.getTasksByUser(userId);
    }

    @GetMapping("/analytics/priority")
    public Map<Priority, Long> getTaskCountByPriority() {
        return taskService.getTaskCountByPriority();
    }

    @GetMapping("/analytics/status")
    public Map<Status, Long> getTaskCountByStatus() {
        return taskService.getTaskCountByStatus();
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable Long taskId) {
        taskService.deleteTask(taskId);
    }
}
