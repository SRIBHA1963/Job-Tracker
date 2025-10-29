package com.example.jobtracker.repo;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.example.jobtracker.model.JobApplication;

/**
 * Data access abstraction.
 * This lets us swap storage later without touching controllers.
 */
public interface JobRepository {

    JobApplication save(JobApplication job);

    Optional<JobApplication> findById(UUID id);

    List<JobApplication> findAll();

    void deleteById(UUID id);

    boolean existsById(UUID id);
}
