package com.vishnu.releasemanagement.service;

import com.vishnu.releasemanagement.dto.ApplicationResponse;
import com.vishnu.releasemanagement.dto.CreateApplicationRequest;
import com.vishnu.releasemanagement.entity.Application;
import com.vishnu.releasemanagement.exception.ApiException;
import com.vishnu.releasemanagement.repository.ApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationServiceImpl(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    @Override
    @Transactional
    public ApplicationResponse create(CreateApplicationRequest req) {
        String name = req.getName().trim();

        if (applicationRepository.existsByNameIgnoreCase(name)) {
            throw new ApiException("Application with name '" + name + "' already exists");
        }

        Application app = new Application();
        app.setName(name);
        app.setDescription(req.getDescription());

        Application saved = applicationRepository.save(app);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ApplicationResponse> list() {
        return applicationRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ApplicationResponse getById(Long id) {
        Application app = applicationRepository.findById(id)
                .orElseThrow(() -> new ApiException("Application not found: id=" + id));
        return toResponse(app);
    }

    private ApplicationResponse toResponse(Application app) {
        return new ApplicationResponse(
                app.getId(),
                app.getName(),
                app.getDescription(),
                app.getCreatedAt()
        );
    }
}
