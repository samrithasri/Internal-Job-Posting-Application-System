package com.examly.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.JobApplication;

public interface JobApplicationService {
    JobApplication addJobApplication(JobApplication jobApplication);
    Page<JobApplication> getAllJobApplications(Pageable pageable);
    JobApplication getJobApplicationById(Long id);
    JobApplication updateJobApplication(Long id, JobApplication jobApplication);
    void deleteJobApplication(Long id);
}