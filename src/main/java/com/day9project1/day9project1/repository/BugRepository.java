package com.day9project1.day9project1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.day9project1.day9project1.domain.Bug;
public interface BugRepository extends JpaRepository<Bug, Long> {
    
    List<Bug> findByProjectId(Long projectId);
    List<Bug> findByStatus(String status);
    List<Bug> findByPriority(String priority);
    
}
