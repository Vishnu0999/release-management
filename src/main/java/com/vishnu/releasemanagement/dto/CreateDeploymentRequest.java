package com.vishnu.releasemanagement.dto;

import com.vishnu.releasemanagement.entity.Environment;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateDeploymentRequest {

    @NotNull
    private Environment environment;

    @Size(max = 200)
    private String deployedBy;

    @Size(max = 500)
    private String notes;

    public Environment getEnvironment() { return environment; }
    public void setEnvironment(Environment environment) { this.environment = environment; }

    public String getDeployedBy() { return deployedBy; }
    public void setDeployedBy(String deployedBy) { this.deployedBy = deployedBy; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
