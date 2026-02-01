package com.vishnu.releasemanagement.service;

import com.vishnu.releasemanagement.dto.CreateReleaseRequest;
import com.vishnu.releasemanagement.dto.ReleaseResponse;
import com.vishnu.releasemanagement.entity.Application;
import com.vishnu.releasemanagement.entity.Release;
import com.vishnu.releasemanagement.entity.ReleaseStatus;
import com.vishnu.releasemanagement.exception.ApiException;
import com.vishnu.releasemanagement.repository.ApplicationRepository;
import com.vishnu.releasemanagement.repository.ReleaseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReleaseServiceImpl implements ReleaseService {

    private final ApplicationRepository applicationRepository;
    private final ReleaseRepository releaseRepository;

    public ReleaseServiceImpl(ApplicationRepository applicationRepository, ReleaseRepository releaseRepository) {
        this.applicationRepository = applicationRepository;
        this.releaseRepository = releaseRepository;
    }

    @Override
    @Transactional
    public ReleaseResponse createRelease(Long applicationId, CreateReleaseRequest req) {
        Application app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ApiException("Application not found: id=" + applicationId));

        String version = req.getVersion().trim();

        // Unique constraint will protect too, but we give a clean message:
        boolean versionExists = releaseRepository.findByApplicationIdOrderByCreatedAtDesc(applicationId)
                .stream()
                .anyMatch(r -> r.getVersion().equalsIgnoreCase(version));

        if (versionExists) {
            throw new ApiException("Release version '" + version + "' already exists for applicationId=" + applicationId);
        }

        Release release = new Release();
        release.setApplication(app);
        release.setVersion(version);
        release.setReleaseNotes(req.getReleaseNotes());
        release.setStatus(ReleaseStatus.DRAFT);

        Release saved = releaseRepository.save(release);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReleaseResponse> listReleases(Long applicationId) {
        // Validate app exists (better UX)
        if (!applicationRepository.existsById(applicationId)) {
            throw new ApiException("Application not found: id=" + applicationId);
        }

        return releaseRepository.findByApplicationIdOrderByCreatedAtDesc(applicationId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ReleaseResponse getById(Long releaseId) {
        Release release = releaseRepository.findById(releaseId)
                .orElseThrow(() -> new ApiException("Release not found: id=" + releaseId));
        return toResponse(release);
    }

    private ReleaseResponse toResponse(Release r) {
        return new ReleaseResponse(
                r.getId(),
                r.getApplication().getId(),
                r.getVersion(),
                r.getReleaseNotes(),
                r.getStatus(),
                r.getCreatedAt()
        );
    }
}
