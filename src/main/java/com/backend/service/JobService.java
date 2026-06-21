package com.backend.service;

import com.backend.dto.CreateJobRequestDTO;
import com.backend.dto.JobResponseDTO;
import com.backend.entities.Company;
import com.backend.entities.Job;
import com.backend.entities.enums.Industry;
import com.backend.entities.enums.JobStatus;
import com.backend.entities.enums.JobType;
import com.backend.exceptions.InvalidOperationException;
import com.backend.exceptions.ResourceNotFoundException;
import com.backend.repository.CompanyRepository;
import com.backend.repository.JobRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class JobService {

    private final CompanyRepository companyRepository;
    private final JobRepository jobRepository;
    private final ModelMapper modelMapper;

    public JobResponseDTO postNewJob(@NonNull CreateJobRequestDTO job) {

        Company company = companyRepository
                .findById(job.company())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Company not found with id : " + job.company()));

        Job jobEntity = modelMapper.map(job, Job.class); //takes job dto and maps it to job entity
        jobEntity.setJobType(JobType.CONTRACT);
        jobEntity.setStatus(JobStatus.AVAILABLE);
        jobEntity.setCompany(company);

        jobRepository.save(jobEntity);

        return modelMapper.map(jobEntity, JobResponseDTO.class); //map entity back to dto
    }

    public List<Job> findAllJobByLocation(String location) {

        List<Job> jobs = jobRepository.findByLocation(location);

        if (jobs.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No jobs found for location : " + location);
        }

        return jobs;
    }

    public long deleteJobs(JobType jobType, String companyName) {

        long deletedCount =
                jobRepository.deleteByJobTypeAndCompanyName(
                        jobType,
                        companyName);

        if (deletedCount == 0) {
            throw new ResourceNotFoundException(
                    "No matching jobs found to delete");
        }

        return deletedCount;
    }

    public String updateSalaryByCompanyIdAndJobTitle(
            Long salary,
            String title,
            Long companyId) {

        int updatedRows =
                jobRepository.updateSalaryByTitleAndCompany(
                        salary,
                        title,
                        companyId);

        if (updatedRows == 0) {
            throw new ResourceNotFoundException(
                    "Job not found with title: "
                            + title
                            + " and companyId: "
                            + companyId);
        }

        return "Salary updated successfully";
    }

    public List<Job> getAllJobsByIndustryTypeAndMinSalary(
            Industry industry,
            Long salary) {

        List<Job> jobs =
                jobRepository.findByCompany_IndustryAndSalaryGreaterThanEqual(
                        industry,
                        salary);

        if (jobs.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No jobs found for industry: "
                            + industry
                            + " with salary >= "
                            + salary);
        }

        return jobs;
    }

    public String updateStatusByCompanyAndJobType(
            JobStatus status,
            String companyName,
            JobType jobType) {

        int updatedRows =
                jobRepository.updateStatusByCompanyAndJobType(
                        status,
                        companyName,
                        jobType);

        if (updatedRows == 0) {
            throw new InvalidOperationException(
                    "No jobs found for company: "
                            + companyName
                            + " and job type: "
                            + jobType);
        }

        return "Status updated successfully";
    }
}