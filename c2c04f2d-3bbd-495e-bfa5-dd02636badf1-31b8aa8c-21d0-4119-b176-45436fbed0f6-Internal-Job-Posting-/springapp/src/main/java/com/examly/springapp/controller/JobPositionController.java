package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.JobPosition;
import com.examly.springapp.service.JobPositionService;
import java.util.List;

@RestController
@RequestMapping("/api/job-positions")
public class JobPositionController {
    
    @Autowired
    private JobPositionService jobPositionService;
    
    @PostMapping
    public ResponseEntity<JobPosition> addJobPosition(@RequestBody JobPosition jobPosition) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobPositionService.addJobPosition(jobPosition));
    }
    
    @GetMapping
    public ResponseEntity<List<JobPosition>> getAllJobPositions() {
        return ResponseEntity.ok(jobPositionService.getAllJobPositionsList());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<JobPosition> getJobPositionById(@PathVariable Long id) {
        return ResponseEntity.ok(jobPositionService.getJobPositionById(id));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<JobPosition> updateJobPosition(@PathVariable Long id, @RequestBody JobPosition jobPosition) {
        return ResponseEntity.ok(jobPositionService.updateJobPosition(id, jobPosition));
    }
    
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<JobPosition>> searchJobPositions(@PathVariable String keyword) {
        return ResponseEntity.ok(jobPositionService.searchJobPositions(keyword));
    }
}