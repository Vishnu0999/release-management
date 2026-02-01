package com.vishnu.releasemanagement.controller;

import com.vishnu.releasemanagement.dto.CreateReleaseRequest;
import com.vishnu.releasemanagement.dto.ReleaseResponse;
import com.vishnu.releasemanagement.service.ReleaseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ReleaseController {

    private final ReleaseService releaseService;

    public ReleaseController(ReleaseService releaseService) {
        this.releaseService = releaseService;
    }

    // Create release under an application
    @PostMapping("/applications/{appId}/releases")
    public ReleaseResponse create(@PathVariable Long appId, @Valid @RequestBody CreateReleaseRequest req) {
        return releaseService.createRelease(appId, req);
    }

    // List releases for an application
    @GetMapping("/applications/{appId}/releases")
    public List<ReleaseResponse> list(@PathVariable Long appId) {
        return releaseService.listReleases(appId);
    }

    // Get release by id
    @GetMapping("/releases/{releaseId}")
    public ReleaseResponse getById(@PathVariable Long releaseId) {
        return releaseService.getById(releaseId);
    }
}
