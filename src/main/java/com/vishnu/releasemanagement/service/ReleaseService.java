package com.vishnu.releasemanagement.service;

import com.vishnu.releasemanagement.dto.CreateReleaseRequest;
import com.vishnu.releasemanagement.dto.ReleaseResponse;

import java.util.List;

public interface ReleaseService {
    ReleaseResponse createRelease(Long applicationId, CreateReleaseRequest req);
    List<ReleaseResponse> listReleases(Long applicationId);
    ReleaseResponse getById(Long releaseId);
}
