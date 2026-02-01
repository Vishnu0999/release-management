package com.vishnu.releasemanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateReleaseRequest {

    @NotBlank
    @Size(max = 30)
    private String version; // "1.0.0"

    @Size(max = 500)
    private String releaseNotes;

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getReleaseNotes() { return releaseNotes; }
    public void setReleaseNotes(String releaseNotes) { this.releaseNotes = releaseNotes; }
}
