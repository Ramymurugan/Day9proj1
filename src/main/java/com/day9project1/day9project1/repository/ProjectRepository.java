package com.day9project1.day9project1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.day9project1.day9project1.domain.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    
}
