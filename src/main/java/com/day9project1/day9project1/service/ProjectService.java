package com.day9project1.day9project1.service;

import java.util.List;

import com.day9project1.day9project1.domain.Project;

public interface ProjectService {
    List<Project> getAllProjects();
    Project getProjectById(Long id);
    Project createProject(Project project);
}