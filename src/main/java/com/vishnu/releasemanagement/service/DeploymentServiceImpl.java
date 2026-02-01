package com.vishnu.releasemanagement.service;

import com.vishnu.releasemanagement.dto.CreateDeploymentRequest;
import com.vishnu.releasemanagement.dto.DeploymentResponse;
import com.vishnu.releasemanagement.dto.UpdateDeploymentStatusRequest;
import com.vishnu.releasemanagement.entity.Deployment;
import com.vishnu.releasemanagement.entity.Release;
import com.vishnu.releasemanagement.entity.DeploymentStatus;
import com.vishnu.releasemanagement.exception.ApiException;
import com.vishnu.releasemanagement.repository.DeploymentRepository;
import com.vishnu.releasemanagement.repository.ReleaseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class DeploymentServiceImpl implements DeploymentService {

    private final ReleaseRepository releaseRepository;
    private final DeploymentRepository deploymentRepository;

    public DeploymentServiceImpl(ReleaseRepository releaseRepository, DeploymentRepository deploymentRepository) {
        this.releaseRepository = releaseRepository;
        this.deploymentRepository = deploymentRepository;
    }

    @Override
    @Transactional
    public DeploymentResponse create(Long releaseId, CreateDeploymentRequest req) {
        Release release = releaseRepository.findById(releaseId)
                .orElseThrow(() -> new ApiException("Release not found: id=" + releaseId));

        // prevent duplicate deployment for same env (DB constraint also exists)
        boolean existsEnv = deploymentRepository.findByReleaseId(releaseId)
                .stream()
                .anyMatch(d -> d.getEnvironment() == req.getEnvironment());

        if (existsEnv) {
            throw new ApiException("Deployment already exists for releaseId=" + releaseId +
                    " environment=" + req.getEnvironment());
        }

        Deployment d = new Deployment();
        d.setRelease(release);
        d.setEnvironment(req.getEnvironment());
        d.setStatus(DeploymentStatus.PENDING);
        d.setDeployedBy(req.getDeployedBy());
        d.setNotes(req.getNotes());

        Deployment saved = deploymentRepository.save(d);
        return toResponse(saved);
    }

    @Override
    @Transactional
    public DeploymentResponse updateStatus(Long deploymentId, UpdateDeploymentStatusRequest req) {
        Deployment d = deploymentRepository.findById(deploymentId)
                .orElseThrow(() -> new ApiException("Deployment not found: id=" + deploymentId));

        d.setStatus(req.getStatus());

        // Set deployedAt when it reaches SUCCESS/FAILED/ROLLED_BACK (you can tweak rules later)
        if (req.getStatus() == DeploymentStatus.SUCCESS
                || req.getStatus() == DeploymentStatus.FAILED
                || req.getStatus() == DeploymentStatus.ROLLED_BACK) {
            if (d.getDeployedAt() == null) {
                d.setDeployedAt(Instant.now());
            }
        }

        if (req.getNotes() != null && !req.getNotes().isBlank()) {
            d.setNotes(req.getNotes());
        }

        Deployment saved = deploymentRepository.save(d);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeploymentResponse> listByRelease(Long releaseId) {
        if (!releaseRepository.existsById(releaseId)) {
            throw new ApiException("Release not found: id=" + releaseId);
        }
        return deploymentRepository.findByReleaseId(releaseId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private DeploymentResponse toResponse(Deployment d) {
        return new DeploymentResponse(
                d.getId(),
                d.getRelease().getId(),
                d.getEnvironment(),
                d.getStatus(),
                d.getDeployedBy(),
                d.getDeployedAt(),
                d.getNotes()
        );
    }
}
