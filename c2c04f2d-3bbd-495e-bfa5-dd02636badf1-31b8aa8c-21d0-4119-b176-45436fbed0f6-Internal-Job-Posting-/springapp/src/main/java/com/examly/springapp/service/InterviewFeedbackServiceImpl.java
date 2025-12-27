package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.repository.InterviewFeedbackRepository;
import java.util.List;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService {
    
    @Autowired
    private InterviewFeedbackRepository interviewFeedbackRepository;
    
    @Override
    public InterviewFeedback addInterviewFeedback(InterviewFeedback feedback) {
        return interviewFeedbackRepository.save(feedback);
    }
    
    @Override
    public Page<InterviewFeedback> getAllInterviewFeedbacks(Pageable pageable) {
        return interviewFeedbackRepository.findAll(pageable);
    }
    
    @Override
    public List<InterviewFeedback> getAllInterviewFeedbacksList() {
        return interviewFeedbackRepository.findAll();
    }
    
    @Override
    public InterviewFeedback getInterviewFeedbackById(Long id) {
        return interviewFeedbackRepository.findById(id).orElse(null);
    }
    
    @Override
    public InterviewFeedback updateInterviewFeedback(Long id, InterviewFeedback feedback) {
        feedback.setFeedbackId(id);
        return interviewFeedbackRepository.save(feedback);
    }
    
    @Override
    public List<InterviewFeedback> getFeedbacksByJobApplication(Long jobApplicationId) {
        return interviewFeedbackRepository.findAll();
    }
}