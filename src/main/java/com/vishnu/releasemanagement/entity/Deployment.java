package com.vishnu.releasemanagement.entity;

import com.vishnu.releasemanagement.entity.DeploymentStatus;
import com.vishnu.releasemanagement.entity.Environment;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

@Entity
@Table(name = "deployments",
        uniqueConstraints = @UniqueConstraint(name = "uk_release_env", columnNames = {"release_id", "environment"}))
public class Deployment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "release_id", nullable = false)
    private Release release;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Environment environment;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private DeploymentStatus status = DeploymentStatus.PENDING;

    @Size(max = 200)
    @Column(length = 200)
    private String deployedBy;

    private Instant deployedAt;

    @Size(max = 500)
    @Column(length = 500)
    private String notes;

    public Deployment() {}

    public Long getId() { return id; }

    public Release getRelease() { return release; }
    public void setRelease(Release release) { this.release = release; }

    public Environment getEnvironment() { return environment; }
    public void setEnvironment(Environment environment) { this.environment = environment; }

    public DeploymentStatus getStatus() { return status; }
    public void setStatus(DeploymentStatus status) { this.status = status; }

    public String getDeployedBy() { return deployedBy; }
    public void setDeployedBy(String deployedBy) { this.deployedBy = deployedBy; }

    public Instant getDeployedAt() { return deployedAt; }
    public void setDeployedAt(Instant deployedAt) { this.deployedAt = deployedAt; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
