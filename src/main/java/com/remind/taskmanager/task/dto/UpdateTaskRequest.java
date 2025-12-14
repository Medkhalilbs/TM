package com.remind.taskmanager.task.dto;

import com.remind.taskmanager.task.entity.TaskStatus;
import jakarta.validation.constraints.Size;

public class UpdateTaskRequest {

    @Size(max = 150)
    private String title;

    @Size(max = 500)
    private String description;

    private TaskStatus status;

    // getters & setters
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

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }
}
