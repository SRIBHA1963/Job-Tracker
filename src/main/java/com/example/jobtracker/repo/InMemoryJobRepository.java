package com.example.jobtracker.repo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.example.jobtracker.model.JobApplication;

/**
 * Thread-safe in-memory map.
 * Key = UUID
 * Value = JobApplication
 *
 * @Repository makes this a Spring bean so it can be injected.
 */
@Repository
public class InMemoryJobRepository implements JobRepository {

    private final Map<UUID, JobApplication> store = new ConcurrentHashMap<>();

    @Override
    public JobApplication save(JobApplication job) {
        store.put(job.getId(), job);
        return job;
    }

    @Override
    public Optional<JobApplication> findById(UUID id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<JobApplication> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void deleteById(UUID id) {
        store.remove(id);
    }

    @Override
    public boolean existsById(UUID id) {
        return store.containsKey(id);
    }
}
