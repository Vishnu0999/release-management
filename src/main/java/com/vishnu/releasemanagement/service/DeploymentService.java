package com.vishnu.releasemanagement.service;

import com.vishnu.releasemanagement.dto.CreateDeploymentRequest;
import com.vishnu.releasemanagement.dto.DeploymentResponse;
import com.vishnu.releasemanagement.dto.UpdateDeploymentStatusRequest;

import java.util.List;

public interface DeploymentService {
    DeploymentResponse create(Long releaseId, CreateDeploymentRequest req);
    DeploymentResponse updateStatus(Long deploymentId, UpdateDeploymentStatusRequest req);
    List<DeploymentResponse> listByRelease(Long releaseId);
}
