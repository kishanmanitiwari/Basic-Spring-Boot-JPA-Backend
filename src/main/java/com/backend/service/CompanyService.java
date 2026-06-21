package com.backend.service;


import com.backend.entities.Company;
import com.backend.entities.enums.Industry;
import com.backend.exceptions.ResourceNotFoundException;
import com.backend.repository.CompanyRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CompanyService {
    private final CompanyRepository dao;

    public List<Company> getAllCompaniesByLocationAndIndustry(String department, String location) {
        return dao.findAllByIndustryAndLocation(Industry.valueOf(department), location);
    }

    public Company findById(Long id) {
        return dao.findById(id).orElseThrow(() -> new ResourceNotFoundException("No company found with id: " + id));
    }
}
