package com.smarttask.taskmanager.dto.task;

import com.smarttask.taskmanager.entity.User;
import com.smarttask.taskmanager.enums.Priority;
import com.smarttask.taskmanager.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class TaskRequestDTO {
    @NotBlank
    private String title;

    @Size(max = 500)
    private String description;

    @NotNull
    private Status status;

    @NotNull
    private Priority priority;

    @NotNull
    private Long userId;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Long getUserId() {
        return userId;
    }

    public  void setUserId(Long user_id) {
        this.userId = user_id;
    }
}
