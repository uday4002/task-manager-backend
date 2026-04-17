package com.smarttask.taskmanager.dto.comment;

import com.smarttask.taskmanager.dto.user.PartialUserResponseDTO;

import java.time.LocalDateTime;

public class CommentResponseDTO {
    private Long id;
    private String message;
    private LocalDateTime createdAt;
    private PartialUserResponseDTO user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public PartialUserResponseDTO getUser() {
        return user;
    }

    public void setUser(PartialUserResponseDTO user) {
        this.user = user;
    }
}
