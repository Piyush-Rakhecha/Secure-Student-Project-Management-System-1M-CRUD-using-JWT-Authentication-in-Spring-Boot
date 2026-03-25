package com.capgemini.controller;

import com.capgemini.model.entity.Project;
import com.capgemini.model.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    // Add project to a student
    @PostMapping("/{studentId}")
    public Project addProject(@PathVariable Integer studentId,
                              @RequestBody Project project) {
        return projectService.addProject(studentId, project);
    }

    // Get all projects of a student
    @GetMapping("/{studentId}")
    public List<Project> getProjects(@PathVariable Integer studentId) {
        return projectService.getProjectsByStudent(studentId);
    }
}