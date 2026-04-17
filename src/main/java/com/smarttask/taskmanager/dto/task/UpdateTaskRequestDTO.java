package com.smarttask.taskmanager.dto.task;

import com.smarttask.taskmanager.enums.Priority;
import com.smarttask.taskmanager.enums.Status;

public class UpdateTaskRequestDTO {
    private String title;
    private String description;
    private Status status;
    private Priority priority;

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
}
