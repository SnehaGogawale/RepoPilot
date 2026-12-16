
package com.repopilot.backend.model;

public record Project(
        Long id,
        String name,
        String description,
        String status
) {
}
