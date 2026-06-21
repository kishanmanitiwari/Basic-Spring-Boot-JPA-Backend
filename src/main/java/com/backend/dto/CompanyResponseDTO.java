package com.backend.dto;

import com.backend.entities.enums.Industry;

public record CompanyResponseDTO(
        Long id,
        String name,
        String location,
        Industry industry
) {
}