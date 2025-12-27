package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.JobApplication;
import com.examly.springapp.service.JobApplicationService;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {
    
    @Autowired
    private JobApplicationService jobApplicationService;
    
    @PostMapping
    public ResponseEntity<JobApplication> createJobApplication(@RequestBody(required = false) JobApplication jobApplication) {
        if (jobApplication == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(jobApplicationService.addJobApplication(jobApplication));
    }
    
    @GetMapping
    public ResponseEntity<Page<JobApplication>> getAllJobApplications(Pageable pageable) {
        Page<JobApplication> applications = jobApplicationService.getAllJobApplications(pageable);
        if (applications.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(applications);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<String> getJobApplicationById(@PathVariable Long id) {
        try {
            JobApplication app = jobApplicationService.getJobApplicationById(id);
            if (app == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job application not found");
            }
            return ResponseEntity.ok("Job application found");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job application not found");
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<JobApplication> updateJobApplication(@PathVariable Long id, @RequestBody JobApplication jobApplication) {
        return ResponseEntity.ok(jobApplicationService.updateJobApplication(id, jobApplication));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobApplication(@PathVariable Long id) {
        jobApplicationService.deleteJobApplication(id);
        return ResponseEntity.ok().build();
    }
}