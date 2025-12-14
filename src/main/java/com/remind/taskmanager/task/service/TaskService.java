package com.remind.taskmanager.task.service;

import com.remind.taskmanager.task.exception.TaskAlreadyExistsException;
import com.remind.taskmanager.task.exception.TaskNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.remind.taskmanager.task.entity.Task;
import com.remind.taskmanager.task.entity.TaskStatus;
import com.remind.taskmanager.task.repository.TaskRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class TaskService {

    private static final Logger log = LoggerFactory.getLogger(TaskService.class);
    private final TaskRepository taskRepository;



    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    //--create, read, update, delete (CRUD) methods will be implemented here--

    public Task create(Task task) {
        if(taskRepository.existsByTitle(task.getTitle())) {
            throw new TaskAlreadyExistsException(task.getTitle());
        }
        task.setStatus(TaskStatus.TODO);
        return taskRepository.save(task);
    }

    public List<Task> getAll() {
        return taskRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Task getById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Task> getByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    public Task update(Long id, String title, String description, TaskStatus status) {

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        if (title != null) {
            task.setTitle(title);
        }

        if (description != null) {
            task.setDescription(description);
        }
        if (status != null) {
            task.setStatus(status);
        }

        return taskRepository.save(task);
    }


    public void delete(Long id) {

        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }

        taskRepository.deleteById(id);
    }

}
