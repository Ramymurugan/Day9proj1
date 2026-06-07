package com.day9project1.day9project1.service;

import java.util.List;

import com.day9project1.day9project1.domain.Bug;

public interface BugService { 
    List<Bug> getAllBugs();
    Bug getBugById(Long id);
    Bug createBug(Bug bug);
    Bug deleteBug(Long id);
    List<Bug> getBugsByProjectId(Long projectId);
    List<Bug> getBugsByStatus(String status);
    List<Bug> getBugsByPriority(String priority);
}
