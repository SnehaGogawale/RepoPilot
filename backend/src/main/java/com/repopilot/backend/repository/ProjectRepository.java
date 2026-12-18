
package com.repopilot.backend.repository;

import com.repopilot.backend.model.Project;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProjectRepository {

    private final List<Project> projects = List.of(
            new Project(
                    1L,
                    "RepoPilot",
                    "AI-powered developer platform",
                    "IN_PROGRESS"
            ),
            new Project(
                    2L,
                    "Task Manager",
                    "Personal productivity application",
                    "COMPLETED"
            ),
            new Project(
                    3L,
                    "Code Analyzer",
                    "Automated code analysis tool",
                    "PLANNED"
            )
    );

    public List<Project> findAll() {
        return projects;
    }

    public Optional<Project> findById(Long id) {
        return projects.stream()
                .filter(project -> project.id().equals(id))
                .findFirst();
    }
}
