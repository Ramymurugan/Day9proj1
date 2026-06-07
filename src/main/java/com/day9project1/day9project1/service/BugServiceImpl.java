package com.day9project1.day9project1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.day9project1.day9project1.domain.Bug;
import com.day9project1.day9project1.repository.BugRepository;

@Service
public class BugServiceImpl implements BugService {
    @Autowired
    private BugRepository bugRepo;
    public List<Bug> getAllBugs() {
        return bugRepo.findAll();
    }

    @Override
    public Bug getBugById(Long id) {
        return bugRepo.findById(id).orElse(null);
    }
    @Override
    public Bug createBug(Bug bug) {
        return bugRepo.save(bug);
    }
    @Override
    public Bug deleteBug(Long id) {
        Bug bug = getBugById(id);
        if (bug != null) {
            bugRepo.delete(bug);
        }
        return bug;
    }
    @Override
    public List<Bug> getBugsByProjectId(Long projectId) {
        return bugRepo.findByProjectId(projectId);
    }
    @Override
    public List<Bug> getBugsByStatus(String status) {
        return bugRepo.findByStatus(status);
    }
    @Override
    public List<Bug> getBugsByPriority(String priority) {
        return bugRepo.findByPriority(priority);
    }
}
