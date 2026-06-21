package com.backend.controller;

import com.backend.entities.Company;
import com.backend.service.CompanyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/company")
@RequiredArgsConstructor
@Slf4j
public class CompanyController {
    private final CompanyService companyService;

    //get all company by department and location
    @GetMapping
    public ResponseEntity<List<Company>> getAllCompaniesByLocationAndIndustry(
            @RequestParam String department,
            @RequestParam String location) {

        return ResponseEntity.ok(
                companyService.getAllCompaniesByLocationAndIndustry(
                        department,
                        location
                )
        );
    }

    @GetMapping("/{id}")
    //This is best practice return a response entity with the company object if there is a
    //exception global exception handler will intercept it and wrap it in a response entity
    //So Avoid using ? in controller
    public ResponseEntity<Company> getCompany(@PathVariable Long id) {

        return ResponseEntity.ok(companyService.findById(id));
    }

}
