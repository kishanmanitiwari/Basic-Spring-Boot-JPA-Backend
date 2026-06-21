package com.backend.controller;

import com.backend.dto.CreateJobRequestDTO;
import com.backend.dto.JobResponseDTO;
import com.backend.entities.Job;
import com.backend.entities.enums.Industry;
import com.backend.entities.enums.JobStatus;
import com.backend.entities.enums.JobType;
import com.backend.service.JobService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
@RequiredArgsConstructor
@Slf4j
public class JobController {

    private final JobService jobService;

    @PostMapping
    public ResponseEntity<JobResponseDTO> createJob(
            @RequestBody CreateJobRequestDTO request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(jobService.postNewJob(request));
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<Job>> getAllJobByLocation(
            @PathVariable String location) {

        return ResponseEntity.ok(
                jobService.findAllJobByLocation(location)
        );
    }

    @DeleteMapping
    public ResponseEntity<Long> deleteJobs(
            @RequestParam JobType jobType,
            @RequestParam String companyName) {

        return ResponseEntity.ok(
                jobService.deleteJobs(jobType, companyName)
        );
    }

    @PatchMapping("/salary")
    public ResponseEntity<String> updateSalary(
            @RequestParam Long salary,
            @RequestParam String title,
            @RequestParam Long companyId) {

        return ResponseEntity.ok(
                jobService.updateSalaryByCompanyIdAndJobTitle(
                        salary,
                        title,
                        companyId
                )
        );
    }

    @GetMapping("/search")
    public ResponseEntity<List<Job>>
    getAllJobsByIndustryTypeAndMinSalary(
            @RequestParam Industry industry,
            @RequestParam Long salary) {

        return ResponseEntity.ok(
                jobService.getAllJobsByIndustryTypeAndMinSalary(
                        industry,
                        salary
                )
        );
    }

    @PatchMapping("/status")
    public ResponseEntity<String> updateStatusByCompanyAndJobType(
            @RequestParam JobStatus status,
            @RequestParam String companyName,
            @RequestParam JobType jobType) {

        return ResponseEntity.ok(
                jobService.updateStatusByCompanyAndJobType(
                        status,
                        companyName,
                        jobType
                )
        );
    }
}