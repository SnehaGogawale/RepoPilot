package com.repopilot.backend.repository;

import com.repopilot.backend.model.Project;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.Pageable;
@Repository
public interface ProjectRepository
        extends JpaRepository<Project, Long> {
Page<Project> findAllByUser_IdAndStatusIgnoreCase(
    Long userId,
    String status,
    Pageable pageable
);
Page<Project> findByUser_IdAndNameContainingIgnoreCaseOrUser_IdAndDescriptionContainingIgnoreCase(
    Long userId1,
    String name,
    Long userId2,
    String description,
    Pageable pageable
);
    List<Project> findAllByUser_Id(Long userId);
Page<Project> findAllByUser_Id(Long userId, Pageable pageable);
    Optional<Project> findByIdAndUser_Id(
            Long projectId,
            Long userId
    );
}