package com.repopilot.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.repopilot.backend.dto.ProjectRequest;
import com.repopilot.backend.dto.ProjectResponse;
import com.repopilot.backend.exception.ProjectNotFoundException;
import com.repopilot.backend.model.Project;
import com.repopilot.backend.model.User;
import com.repopilot.backend.repository.ProjectRepository;
import com.repopilot.backend.repository.UserRepository;

@Service
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectService(
            ProjectRepository projectRepository,
            UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }
    public Page<ProjectResponse> getAllProjects(
        String email, Pageable pageable) {

    User user = findUser(email);

    return projectRepository
            .findAllByUser_Id(user.getId(), pageable)
            .map(this::convertToResponse);
}public Page<ProjectResponse> getProjectsByStatus(
        String email,
        String status,
        Pageable pageable) {

    User user = findUser(email);
if (!List.of("ACTIVE", "COMPLETED", "PENDING").contains(
        status.toUpperCase())) {
    throw new IllegalArgumentException("Invalid project status");
}
    return projectRepository
            .findAllByUser_IdAndStatusIgnoreCase(
                user.getId(), status, pageable
            )
            .map(this::convertToResponse);
}
public Page<ProjectResponse> searchProjects(
        String email,
        String keyword,
        Pageable pageable) {

    User user = findUser(email);

    return projectRepository
        .findByUser_IdAndNameContainingIgnoreCaseOrUser_IdAndDescriptionContainingIgnoreCase(
            user.getId(), keyword,
            user.getId(), keyword,
            pageable
        )
        .map(this::convertToResponse);
}

    public List<ProjectResponse> getAllProjects(String email) {

        User user = findUser(email);

        return projectRepository.findAllByUser_Id(user.getId())
            .stream()
            .map(this::convertToResponse)
            .toList();
    }

    public ProjectResponse getProjectById(Long id, String email) {

        User user = findUser(email);
        Project project = findProject(id, user.getId());

        return convertToResponse(project);
    }

    public ProjectResponse createProject(
            ProjectRequest request,
            String email) {

        User user = findUser(email);

        Project project = new Project(
            null,
            request.name(),
            request.description(),
            request.status()
        );

        project.setUser(user);

        Project savedProject = projectRepository.save(project);

        return convertToResponse(savedProject);
    }

    public ProjectResponse updateProject(
            Long id,
            ProjectRequest request,
            String email) {

        User user = findUser(email);
        Project project = findProject(id, user.getId());

        project.setName(request.name());
        project.setDescription(request.description());
        project.setStatus(request.status());

        Project updatedProject = projectRepository.save(project);

        return convertToResponse(updatedProject);
    }

    public void deleteProject(Long id, String email) {

        User user = findUser(email);
        Project project = findProject(id, user.getId());

        projectRepository.delete(project);
    }

    private User findUser(String email) {

        return userRepository.findByEmail(email)
            .orElseThrow(() ->
                new IllegalStateException(
                    "Authenticated user does not exist"
                )
            );
    }

    private Project findProject(Long id, Long userId) {

        return projectRepository.findByIdAndUser_Id(id, userId)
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