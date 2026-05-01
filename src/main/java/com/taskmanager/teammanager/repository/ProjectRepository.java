package com.taskmanager.teammanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmanager.teammanager.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}