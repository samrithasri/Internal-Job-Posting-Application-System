package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.service.InterviewFeedbackService;
import java.util.List;

@RestController
@RequestMapping("/api/interview-feedbacks")
public class InterviewFeedbackController {
    
    @Autowired
    private InterviewFeedbackService interviewFeedbackService;
    
    @PostMapping
    public ResponseEntity<InterviewFeedback> addInterviewFeedback(@RequestBody InterviewFeedback feedback) {
        return ResponseEntity.status(HttpStatus.CREATED).body(interviewFeedbackService.addInterviewFeedback(feedback));
    }
    
    @GetMapping
    public ResponseEntity<List<InterviewFeedback>> getAllInterviewFeedbacks() {
        return ResponseEntity.ok(interviewFeedbackService.getAllInterviewFeedbacksList());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<InterviewFeedback> getInterviewFeedbackById(@PathVariable Long id) {
        return ResponseEntity.ok(interviewFeedbackService.getInterviewFeedbackById(id));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<InterviewFeedback> updateInterviewFeedback(@PathVariable Long id, @RequestBody InterviewFeedback feedback) {
        return ResponseEntity.ok(interviewFeedbackService.updateInterviewFeedback(id, feedback));
    }
    
    @GetMapping("/application/{jobApplicationId}")
    public ResponseEntity<List<InterviewFeedback>> getFeedbacksByJobApplication(@PathVariable Long jobApplicationId) {
        return ResponseEntity.ok(interviewFeedbackService.getFeedbacksByJobApplication(jobApplicationId));
    }
}