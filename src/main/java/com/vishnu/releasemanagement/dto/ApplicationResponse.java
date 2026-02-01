package com.vishnu.releasemanagement.dto;

import java.time.Instant;

public class ApplicationResponse {
    private Long id;
    private String name;
    private String description;
    private Instant createdAt;

    public ApplicationResponse(Long id, String name, String description, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Instant getCreatedAt() { return createdAt; }
}
