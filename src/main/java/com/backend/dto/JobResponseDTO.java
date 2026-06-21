package com.backend.dto;

import com.backend.entities.enums.JobStatus;
import com.backend.entities.enums.JobType;

import java.time.LocalDateTime;

public record JobResponseDTO(
        Long id,
        String title,
        String description,
        Long salary,
        String location,
        JobType jobType,
        JobStatus status,
        LocalDateTime postedDate,
        CompanyResponseDTO company
) {
}

