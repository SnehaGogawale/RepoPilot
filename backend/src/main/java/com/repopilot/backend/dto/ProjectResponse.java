package com.repopilot.backend.dto;

public record ProjectResponse(
    Long id,
    String name,
    String description,
    String status
) {
}