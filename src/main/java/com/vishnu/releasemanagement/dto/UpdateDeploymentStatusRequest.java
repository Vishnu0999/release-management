package com.vishnu.releasemanagement.dto;

import com.vishnu.releasemanagement.entity.DeploymentStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UpdateDeploymentStatusRequest {

    @NotNull
    private DeploymentStatus status;

    @Size(max = 500)
    private String notes;

    public DeploymentStatus getStatus() { return status; }
    public void setStatus(DeploymentStatus status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
