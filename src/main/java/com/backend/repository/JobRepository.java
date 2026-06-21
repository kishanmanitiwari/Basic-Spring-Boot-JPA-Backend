package com.backend.repository;

import com.backend.entities.Job;
import com.backend.entities.enums.Industry;
import com.backend.entities.enums.JobStatus;
import com.backend.entities.enums.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
//    3. List all job openings posted by companies , from the specified location
//    Input  - location


    List<Job> findByLocation(String location);

    long deleteByJobTypeAndCompanyName(
            JobType jobType,
            String companyName
    );

    @Modifying
    @Query("update Job j set j.salary = ?1 where j.title = ?2 and j.company.id = ?3")
    int updateSalaryByTitleAndCompany(Long salary, String title, Long company);

    List<Job> findByCompany_IndustryAndSalaryGreaterThanEqual(Industry industry, Long salary);

    @Modifying
    @Query("update Job j set j.status = ?1 where j.company.name = ?2 and j.jobType = ?3")
    int updateStatusByCompanyAndJobType(JobStatus status, String companyName, JobType jobType); //
    
    //    6. List all the jobs , from specific industry type & having minimum specified salary.
//    Input - industry type , min salary
//
//    7. Comany needs to update a job status to unavailable (position filled)
//    Input - company name & job title


}