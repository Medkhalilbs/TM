package com.remind.taskmanager.task.exception;

public class TaskAlreadyExistsException extends RuntimeException {

    public TaskAlreadyExistsException(String title) {
        super("Task with title '" + title + "' already exists");
    }
}
