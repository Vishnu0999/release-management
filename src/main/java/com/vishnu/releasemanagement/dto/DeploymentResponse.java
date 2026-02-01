package com.vishnu.releasemanagement.dto;

import com.vishnu.releasemanagement.entity.DeploymentStatus;
import com.vishnu.releasemanagement.entity.Environment;

import java.time.Instant;

public class DeploymentResponse {
    private Long id;
    private Long releaseId;
    private Environment environment;
    private DeploymentStatus status;
    private String deployedBy;
    private Instant deployedAt;
    private String notes;

    public DeploymentResponse(Long id, Long releaseId, Environment environment, DeploymentStatus status,
                              String deployedBy, Instant deployedAt, String notes) {
        this.id = id;
        this.releaseId = releaseId;
        this.environment = environment;
        this.status = status;
        this.deployedBy = deployedBy;
        this.deployedAt = deployedAt;
        this.notes = notes;
    }

    public Long getId() { return id; }
    public Long getReleaseId() { return releaseId; }
    public Environment getEnvironment() { return environment; }
    public DeploymentStatus getStatus() { return status; }
    public String getDeployedBy() { return deployedBy; }
    public Instant getDeployedAt() { return deployedAt; }
    public String getNotes() { return notes; }
}
