package com.repopilot.backend.controller;

import java.security.Principal;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.repopilot.backend.dto.ProjectRequest;
import com.repopilot.backend.dto.ProjectResponse;
import com.repopilot.backend.service.ProjectService;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponse>> getAllProjects(
            Principal principal) {

        return ResponseEntity.ok(
            projectService.getAllProjects(principal.getName())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(
            @PathVariable Long id,
            Principal principal) {

        return ResponseEntity.ok(
            projectService.getProjectById(id, principal.getName())
        );
    }

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(
            @Valid @RequestBody ProjectRequest request,
            Principal principal) {

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(projectService.createProject(
                request,
                principal.getName()
            ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProject(
            @PathVariable Long id,
            @Valid @RequestBody ProjectRequest request,
            Principal principal) {

        return ResponseEntity.ok(
            projectService.updateProject(
                id,
                request,
                principal.getName()
            )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(
            @PathVariable Long id,
            Principal principal) {

        projectService.deleteProject(id, principal.getName());

        return ResponseEntity.noContent().build();
    }
}