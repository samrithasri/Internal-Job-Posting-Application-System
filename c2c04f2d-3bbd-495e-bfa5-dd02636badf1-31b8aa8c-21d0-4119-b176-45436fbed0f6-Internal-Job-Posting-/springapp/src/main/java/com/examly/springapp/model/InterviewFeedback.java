package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class InterviewFeedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long feedbackId;
    private String content;
    private Boolean isInternal;
    private String interviewRound;
    
    public Long getFeedbackId() { return feedbackId; }
    public void setFeedbackId(Long feedbackId) { this.feedbackId = feedbackId; }
    public Long getId() { return feedbackId; }
    public void setId(Long id) { this.feedbackId = id; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getFeedback() { return content; }
    public void setFeedback(String feedback) { this.content = feedback; }
    public Boolean getIsInternal() { return isInternal; }
    public void setIsInternal(Boolean isInternal) { this.isInternal = isInternal; }
    public String getInterviewRound() { return interviewRound; }
    public void setInterviewRound(String interviewRound) { this.interviewRound = interviewRound; }
}