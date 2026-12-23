package com.repopilot.backend.controller;

import java.security.Principal;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
public ResponseEntity<Page<ProjectResponse>> getAllProjects(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction,
        Principal principal) {
List<String> allowedSortFields = List.of(
    "id", "name", "status"
);

if (!allowedSortFields.contains(sortBy)) {
    throw new IllegalArgumentException("Invalid sort field");
}

if (!direction.equalsIgnoreCase("asc")
        && !direction.equalsIgnoreCase("desc")) {
    throw new IllegalArgumentException("Invalid sort direction");
}
    Sort sort = direction.equalsIgnoreCase("desc")
            ? Sort.by(sortBy).descending()
            : Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return ResponseEntity.ok(
            projectService.getAllProjects(principal.getName(), pageable)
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
    @GetMapping("/search")
public ResponseEntity<Page<ProjectResponse>> searchProjects(
        @RequestParam String keyword,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        Principal principal) {

    Pageable pageable = PageRequest.of(page, size);

    return ResponseEntity.ok(
        projectService.searchProjects(
            principal.getName(), keyword, pageable
        )
    );
}
    @GetMapping("/filter")
public ResponseEntity<Page<ProjectResponse>> getProjectsByStatus(
        @RequestParam String status,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        Principal principal) {

    Pageable pageable = PageRequest.of(page, size);

    return ResponseEntity.ok(
        projectService.getProjectsByStatus(
            principal.getName(), status, pageable
        )
    );
}
}