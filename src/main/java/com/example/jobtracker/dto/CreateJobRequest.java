package com.example.jobtracker.dto;

import java.time.LocalDate;

import com.example.jobtracker.model.JobStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Input model when creating a new job application.
 * We do NOT take id from client.
 */
public record CreateJobRequest(
        @NotBlank(message = "company is required")
        String company,

        @NotBlank(message = "jobTitle is required")
        String jobTitle,

        @NotNull(message = "status is required")
        JobStatus status,

        @NotNull(message = "appliedDate is required")
        LocalDate appliedDate,

        @NotBlank(message = "location is required")
        String location,

        @NotBlank(message = "source is required")
        String source,

        @Size(max = 2000, message = "notes too long")
        String notes
) {}
