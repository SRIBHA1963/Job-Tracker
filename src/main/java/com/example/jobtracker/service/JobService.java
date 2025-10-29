package com.example.jobtracker.service;

import com.example.jobtracker.dto.CreateJobRequest;
import com.example.jobtracker.dto.JobResponse;
import com.example.jobtracker.dto.UpdateJobRequest;
import com.example.jobtracker.error.NotFoundException;
import com.example.jobtracker.model.JobApplication;
import com.example.jobtracker.repo.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Business logic for job applications.
 *
 * @Service marks it as injectable bean.
 */
@Service
public class JobService {

    private final JobRepository repo;

    public JobService(JobRepository repo) {
        this.repo = repo;
    }

    public JobResponse createJob(CreateJobRequest req) {
        JobApplication job = JobApplication.builder()
                .id(UUID.randomUUID())
                .company(req.company())
                .jobTitle(req.jobTitle())
                .status(req.status())
                .appliedDate(req.appliedDate())
                .location(req.location())
                .source(req.source())
                .notes(req.notes())
                .build();

        repo.save(job);
        return toResponse(job);
    }

    public JobResponse getJobById(UUID id) {
        JobApplication job = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Job with id " + id + " not found"));
        return toResponse(job);
    }

    public List<JobResponse> listJobs() {
        return repo.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public JobResponse updateJob(UUID id, UpdateJobRequest req) {
        JobApplication job = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Job with id " + id + " not found"));

        // Only update fields that are not null in request
        if (req.company() != null) job.setCompany(req.company());
        if (req.jobTitle() != null) job.setJobTitle(req.jobTitle());
        if (req.status() != null) job.setStatus(req.status());
        if (req.appliedDate() != null) job.setAppliedDate(req.appliedDate());
        if (req.location() != null) job.setLocation(req.location());
        if (req.source() != null) job.setSource(req.source());
        if (req.notes() != null) job.setNotes(req.notes());

        repo.save(job);
        return toResponse(job);
    }

    public void deleteJob(UUID id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Job with id " + id + " not found");
        }
        repo.deleteById(id);
    }

    private JobResponse toResponse(JobApplication job) {
        return new JobResponse(
                job.getId(),
                job.getCompany(),
                job.getJobTitle(),
                job.getStatus(),
                job.getAppliedDate(),
                job.getLocation(),
                job.getSource(),
                job.getNotes()
        );
    }
}
