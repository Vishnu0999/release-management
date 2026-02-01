package com.vishnu.releasemanagement.controller;

import com.vishnu.releasemanagement.dto.CreateDeploymentRequest;
import com.vishnu.releasemanagement.dto.DeploymentResponse;
import com.vishnu.releasemanagement.dto.UpdateDeploymentStatusRequest;
import com.vishnu.releasemanagement.service.DeploymentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class DeploymentController {

    private final DeploymentService deploymentService;

    public DeploymentController(DeploymentService deploymentService) {
        this.deploymentService = deploymentService;
    }

    // Create deployment for a release
    @PostMapping("/releases/{releaseId}/deployments")
    public DeploymentResponse create(@PathVariable Long releaseId,
                                     @Valid @RequestBody CreateDeploymentRequest req) {
        return deploymentService.create(releaseId, req);
    }

    // List deployments for a release
    @GetMapping("/releases/{releaseId}/deployments")
    public List<DeploymentResponse> list(@PathVariable Long releaseId) {
        return deploymentService.listByRelease(releaseId);
    }

    // Update deployment status
    @PatchMapping("/deployments/{deploymentId}/status")
    public DeploymentResponse updateStatus(@PathVariable Long deploymentId,
                                           @Valid @RequestBody UpdateDeploymentStatusRequest req) {
        return deploymentService.updateStatus(deploymentId, req);
    }
}
