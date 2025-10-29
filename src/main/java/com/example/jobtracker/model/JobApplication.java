package com.example.jobtracker.model;

import java.time.LocalDate;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Core domain object representing one job application.
 *
 * We store it in memory as a plain Java object.
 *
 * Lombok annotations:
 * @Data -> generates getters, setters, toString, equals, hashCode
 * @Builder -> lets us create objects with builder pattern
 * @NoArgsConstructor -> empty constructor
 * @AllArgsConstructor -> full constructor
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobApplication {

    private UUID id;            // unique ID
    private String company;     // company name
    private String jobTitle;    // role title
    private JobStatus status;   // enum above
    private LocalDate appliedDate; // when you applied
    private String location;    // e.g. "Remote", "NYC"
    private String source;      // e.g. "LinkedIn", "Referral"
    private String notes;       // free text notes
}
