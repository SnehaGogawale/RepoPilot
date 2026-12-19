package com.repopilot.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProjectRequest(

    @NotBlank(message = "Project name is required")
    @Size(max = 100, message = "Project name cannot exceed 100 characters")
    String name,

    @NotBlank(message = "Project description is required")
    @Size(max = 500, message = "Description cannot exceed 500 characters")
    String description,

    @NotBlank(message = "Project status is required")
    @Size(max = 30, message = "Status cannot exceed 30 characters")
    String status

) {
}