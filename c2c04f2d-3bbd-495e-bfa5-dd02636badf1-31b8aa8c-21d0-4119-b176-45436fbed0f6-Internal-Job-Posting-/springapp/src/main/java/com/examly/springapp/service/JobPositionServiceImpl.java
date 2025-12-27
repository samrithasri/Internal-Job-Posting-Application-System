package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.JobPosition;
import com.examly.springapp.repository.JobPositionRepository;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JobPositionServiceImpl implements JobPositionService {
    
    @Autowired
    private JobPositionRepository jobPositionRepository;
    
    @Override
    public JobPosition addJobPosition(JobPosition jobPosition) {
        return jobPositionRepository.save(jobPosition);
    }
    
    @Override
    public Page<JobPosition> getAllJobPositions(Pageable pageable) {
        return jobPositionRepository.findAll(pageable);
    }
    
    @Override
    public List<JobPosition> getAllJobPositionsList() {
        return jobPositionRepository.findAll();
    }
    
    @Override
    public JobPosition getJobPositionById(Long id) {
        return jobPositionRepository.findById(id).orElse(null);
    }
    
    @Override
    public JobPosition updateJobPosition(Long id, JobPosition jobPosition) {
        jobPosition.setPositionId(id);
        return jobPositionRepository.save(jobPosition);
    }
    
    @Override
    public List<JobPosition> searchJobPositions(String keyword) {
        return jobPositionRepository.findAll().stream()
            .filter(job -> job.getPositionTitle().toLowerCase().contains(keyword.toLowerCase()))
            .collect(Collectors.toList());
    }
}