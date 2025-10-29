package com.example.jobtracker.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.jobtracker.dto.CreateJobRequest;
import com.example.jobtracker.dto.JobResponse;
import com.example.jobtracker.dto.UpdateJobRequest;
import com.example.jobtracker.service.JobService;

import jakarta.validation.Valid;

/**
 * REST API layer.
 *
 * @RestController means:
 *   - treat methods as HTTP endpoints
 *   - return JSON
 *
 * @RequestMapping("/api/jobs") means every endpoint here starts with /api/jobs
 */
@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    // Spring will inject JobService automatically via constructor injection
    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    /**
     * Create a new job application.
     * HTTP: POST /api/jobs
     * Request body: JSON mapped to CreateJobRequest
     * Response: 201 Created + JobResponse JSON
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobResponse createJob(@Valid @RequestBody CreateJobRequest request) {
        return jobService.createJob(request);
    }

    /**
     * Get a job by id.
     * HTTP: GET /api/jobs/{id}
     * where {id} is a UUID string
     */
    @GetMapping("/{id}")
    public JobResponse getJob(@PathVariable("id") UUID id) {
        return jobService.getJobById(id);
    }

    /**
     * List all jobs.
     * HTTP: GET /api/jobs
     */
    @GetMapping
    public List<JobResponse> listJobs() {
        return jobService.listJobs();
    }

    /**
     * Update job partially.
     * HTTP: PATCH /api/jobs/{id}
     */
    @PatchMapping("/{id}")
    public JobResponse updateJob(@PathVariable("id") UUID id,
                                 @Valid @RequestBody UpdateJobRequest request) {
        return jobService.updateJob(id, request);
    }

    /**
     * Delete job.
     * HTTP: DELETE /api/jobs/{id}
     * Returns no body, just 204.
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteJob(@PathVariable("id") UUID id) {
        jobService.deleteJob(id);
    }
}
