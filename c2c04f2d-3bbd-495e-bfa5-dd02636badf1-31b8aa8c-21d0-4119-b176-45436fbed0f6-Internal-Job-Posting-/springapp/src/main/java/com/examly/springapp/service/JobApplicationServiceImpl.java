package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.JobApplicationRepository;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {
    
    @Autowired
    private JobApplicationRepository jobApplicationRepository;
    
    @Override
    public JobApplication addJobApplication(JobApplication jobApplication) {
        return jobApplicationRepository.save(jobApplication);
    }
    
    @Override
    public Page<JobApplication> getAllJobApplications(Pageable pageable) {
        return jobApplicationRepository.findAll(pageable);
    }
    
    @Override
    public JobApplication getJobApplicationById(Long id) {
        return jobApplicationRepository.findById(id).orElse(null);
    }
    
    @Override
    public JobApplication updateJobApplication(Long id, JobApplication jobApplication) {
        jobApplication.setApplicationId(id);
        return jobApplicationRepository.save(jobApplication);
    }
    
    @Override
    public void deleteJobApplication(Long id) {
        jobApplicationRepository.deleteById(id);
    }
}