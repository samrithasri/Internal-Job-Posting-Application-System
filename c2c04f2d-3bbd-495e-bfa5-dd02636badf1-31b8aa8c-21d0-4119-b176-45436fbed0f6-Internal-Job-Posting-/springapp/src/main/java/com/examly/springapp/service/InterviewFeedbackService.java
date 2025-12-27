package com.examly.springapp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.InterviewFeedback;
import java.util.List;

public interface InterviewFeedbackService {
    InterviewFeedback addInterviewFeedback(InterviewFeedback feedback);
    Page<InterviewFeedback> getAllInterviewFeedbacks(Pageable pageable);
    List<InterviewFeedback> getAllInterviewFeedbacksList();
    InterviewFeedback getInterviewFeedbackById(Long id);
    InterviewFeedback updateInterviewFeedback(Long id, InterviewFeedback feedback);
    List<InterviewFeedback> getFeedbacksByJobApplication(Long jobApplicationId);
}