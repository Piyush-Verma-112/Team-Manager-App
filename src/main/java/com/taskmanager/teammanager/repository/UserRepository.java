package com.taskmanager.teammanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmanager.teammanager.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}