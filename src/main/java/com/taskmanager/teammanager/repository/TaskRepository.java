package com.taskmanager.teammanager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmanager.teammanager.model.Task;
import com.taskmanager.teammanager.model.User;

public interface TaskRepository extends JpaRepository<Task, Long> {
    long countByStatus(String status);

    long countByStatusNot(String status);

    List<Task> findByAssignedTo(User user);
}