package com.vishnu.releasemanagement.repository;

import com.vishnu.releasemanagement.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application,Long> {
    Optional<Application> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);
}
