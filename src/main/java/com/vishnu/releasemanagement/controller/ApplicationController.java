package com.vishnu.releasemanagement.controller;

import com.vishnu.releasemanagement.dto.ApplicationResponse;
import com.vishnu.releasemanagement.dto.CreateApplicationRequest;
import com.vishnu.releasemanagement.service.ApplicationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ApplicationResponse create(@Valid @RequestBody CreateApplicationRequest req) {
        return applicationService.create(req);
    }

    @GetMapping
    public List<ApplicationResponse> list() {
        return applicationService.list();
    }

    @GetMapping("/{id}")
    public ApplicationResponse getById(@PathVariable Long id) {
        return applicationService.getById(id);
    }
}
