package com.example.jobtracker.dto;

import java.time.LocalDate;

import com.example.jobtracker.model.JobStatus;

import jakarta.validation.constraints.Size;

/**
 * Input model when updating an application.
 * All fields nullable. We only update non-null fields.
 */
public record UpdateJobRequest(
        String company,
        String jobTitle,
        JobStatus status,
        LocalDate appliedDate,
        String location,
        String source,
        @Size(max = 2000, message = "notes too long")
        String notes
) {}
