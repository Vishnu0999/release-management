package com.vishnu.releasemanagement.repository;

import com.vishnu.releasemanagement.entity.Application;
import com.vishnu.releasemanagement.entity.Release;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReleaseRepository extends JpaRepository<Release,Long> {
    List<Release> findByApplicationIdOrderByCreatedAtDesc(Long applicationId);
}
