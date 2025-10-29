package com.example.jobtracker.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.example.jobtracker.model.JobStatus;

/**
 * Output model returned to API consumers.
 * This is what clients see.
 */
public record JobResponse(
        UUID id,
        String company,
        String jobTitle,
        JobStatus status,
        LocalDate appliedDate,
        String location,
        String source,
        String notes
) {}
