package com.examly.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.JobPosition;
import java.util.List;

public interface JobPositionService {
    JobPosition addJobPosition(JobPosition jobPosition);
    Page<JobPosition> getAllJobPositions(Pageable pageable);
    List<JobPosition> getAllJobPositionsList();
    JobPosition getJobPositionById(Long id);
    JobPosition updateJobPosition(Long id, JobPosition jobPosition);
    List<JobPosition> searchJobPositions(String keyword);
}