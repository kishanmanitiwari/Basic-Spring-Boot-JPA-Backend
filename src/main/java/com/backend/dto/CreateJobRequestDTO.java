package com.backend.dto;

import com.backend.entities.enums.JobType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateJobRequestDTO(
        @NotBlank(message = "Job title is required")
        @Size(min = 3, max = 255)
        String title,

        @NotBlank(message = "Description is required")
        String description,

        @NotNull(message = "Salary is required")
        @Positive(message = "Salary must be greater than 0")
        Long salary,

        @NotNull(message = "Company ID is required")
        Long company,

        @NotBlank(message = "Location is required")
        String location,

        @NotNull(message = "Job type is required")
        JobType jobType


) {
}
