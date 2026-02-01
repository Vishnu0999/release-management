package com.vishnu.releasemanagement.service;

import com.vishnu.releasemanagement.dto.CreateApplicationRequest;
import com.vishnu.releasemanagement.entity.Application;
import com.vishnu.releasemanagement.repository.ApplicationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ApplicationServiceTest {

    @Mock
    private ApplicationRepository applicationRepository;

    @InjectMocks
    private ApplicationServiceImpl applicationService;

    @Test
    void shouldCreateApplicationSuccessfully() {
        // Arrange (given)
        CreateApplicationRequest request = new CreateApplicationRequest();
        request.setName("Payments");
        request.setDescription("Payments service");

        when(applicationRepository.existsByNameIgnoreCase("Payments"))
                .thenReturn(false);

        Application savedApp = new Application("Payments", "Payments service");
        when(applicationRepository.save(any(Application.class)))
                .thenReturn(savedApp);

        // Act (when)
        var response = applicationService.create(request);

        // Assert (then)
        assertNotNull(response);
        assertEquals("Payments", response.getName());

        verify(applicationRepository, times(1)).save(any(Application.class));
    }
}
