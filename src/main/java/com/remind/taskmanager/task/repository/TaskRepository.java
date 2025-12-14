package com.remind.taskmanager.task.repository;

import com.remind.taskmanager.task.entity.Task;
import com.remind.taskmanager.task.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);
    List<Task> findByStatusOrderByCreatedAtDesc(TaskStatus status);
    Optional<Task> findByTitle(String title);
    boolean existsByTitle(String title);

    // --- Requête JPQL (long name for function then we use JPSQL ) ---

    @Query("""
           SELECT t
           FROM Task t
           WHERE t.status = :status
             AND t.title LIKE %:keyword%
           """)

    List<Task> searchByStatusAndTitle(TaskStatus status, String keyword);

}
