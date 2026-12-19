package com.repopilot.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.repopilot.backend.dto.ProjectRequest;
import com.repopilot.backend.dto.ProjectResponse;
import com.repopilot.backend.exception.ProjectNotFoundException;
import com.repopilot.backend.model.Project;
import com.repopilot.backend.repository.ProjectRepository;

@Service
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll()
            .stream()
            .map(this::convertToResponse)
            .toList();
    }

    public ProjectResponse getProjectById(Long id) {
        Project project = findProject(id);
        return convertToResponse(project);
    }

    public ProjectResponse createProject(ProjectRequest request) {

        Project project = new Project(
            null,
            request.name(),
            request.description(),
            request.status()
        );

        Project savedProject = projectRepository.save(project);

        return convertToResponse(savedProject);
    }

    public ProjectResponse updateProject(
            Long id,
            ProjectRequest request) {

        Project project = findProject(id);

        project.setName(request.name());
        project.setDescription(request.description());
        project.setStatus(request.status());

        Project updatedProject = projectRepository.save(project);

        return convertToResponse(updatedProject);
    }

    public void deleteProject(Long id) {
        Project project = findProject(id);
        projectRepository.delete(project);
    }

    private Project findProject(Long id) {
        return projectRepository.findById(id)
            .orElseThrow(() -> new ProjectNotFoundException(id));
    }

    private ProjectResponse convertToResponse(Project project) {
        return new ProjectResponse(
            project.getId(),
            project.getName(),
            project.getDescription(),
            project.getStatus()
        );
    }
}