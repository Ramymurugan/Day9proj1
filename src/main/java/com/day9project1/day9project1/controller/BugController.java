package com.day9project1.day9project1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.day9project1.day9project1.domain.Bug;
import com.day9project1.day9project1.service.BugService;

@RestController
@RequestMapping("/bugs")
public class BugController {
    @Autowired
    private BugService bugService;

    @GetMapping
    public List<Bug> getAllBugs() {
        return bugService.getAllBugs();
    }

    @GetMapping("/{id}")
    public Bug getBugById(@PathVariable Long id) {
        return bugService.getBugById(id);
    }

    @GetMapping("/project/{projectId}")
    public List<Bug> getBugsByProjectId(@PathVariable Long projectId) {
        return bugService.getBugsByProjectId(projectId);
    }

    @GetMapping("/status/{status}")
    public List<Bug> getBugsByStatus(@PathVariable String status) {
        return bugService.getBugsByStatus(status);
    }

    @GetMapping("/priority/{priority}")
    public List<Bug> getBugsByPriority(@PathVariable String priority) {
        return bugService.getBugsByPriority(priority);
    }

    @PostMapping
    public Bug createBug(@RequestBody Bug bug) {
        return bugService.createBug(bug);
    }

    @DeleteMapping("/{id}")
    public Bug deleteBug(@PathVariable Long id) {
        return bugService.deleteBug(id);
    }
}