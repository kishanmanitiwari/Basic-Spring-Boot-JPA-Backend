package com.backend.repository;

import com.backend.entities.Company;
import com.backend.entities.enums.Industry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    List<Company> findAllByIndustryAndLocation(Industry industry, String location);

}