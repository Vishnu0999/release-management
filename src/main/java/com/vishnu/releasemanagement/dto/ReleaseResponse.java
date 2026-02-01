package com.vishnu.releasemanagement.dto;

import com.vishnu.releasemanagement.entity.ReleaseStatus;
import com.vishnu.releasemanagement.entity.ReleaseStatus;

import java.time.Instant;

public class ReleaseResponse {
    private Long id;
    private Long applicationId;
    private String version;
    private String releaseNotes;
    private ReleaseStatus status;
    private Instant createdAt;

    public ReleaseResponse(Long id, Long applicationId, String version, String releaseNotes,
                           ReleaseStatus status, Instant createdAt) {
        this.id = id;
        this.applicationId = applicationId;
        this.version = version;
        this.releaseNotes = releaseNotes;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public Long getApplicationId() { return applicationId; }
    public String getVersion() { return version; }
    public String getReleaseNotes() { return releaseNotes; }
    public ReleaseStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
}
