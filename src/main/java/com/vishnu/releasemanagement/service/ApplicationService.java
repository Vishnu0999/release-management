package com.vishnu.releasemanagement.service;

import com.vishnu.releasemanagement.dto.ApplicationResponse;
import com.vishnu.releasemanagement.dto.CreateApplicationRequest;

import java.util.List;

public interface ApplicationService {
    ApplicationResponse create(CreateApplicationRequest req);
    List<ApplicationResponse> list();
    ApplicationResponse getById(Long id);
}
