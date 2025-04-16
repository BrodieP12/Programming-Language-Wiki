package org.example.compiletogether.model.ProgrammingLanguageData;

import org.example.compiletogether.model.User;

import java.time.Instant;

public class SuggestedLanguage {
    private int suggestionId;
    private String name;
    private User submittedBy;
    private Instant dateSubmitted;
    private boolean approved;

    public SuggestedLanguage(String name, User submittedBy) {
        this.name = name;
        this.submittedBy = submittedBy;
        this.dateSubmitted = null;
        this.approved = false;
    }

    public int getSuggestionId() {
        return suggestionId;
    }

    public void setSuggestionId(int suggestionId) {
        this.suggestionId = suggestionId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public User getSubmittedBy() {
        return submittedBy;
    }

    public void setSubmittedBy(User submittedBy) {
        this.submittedBy = submittedBy;
    }

    public Instant getDateSubmitted() {
        return dateSubmitted;
    }

    public void setDateSubmitted(Instant dateSubmitted) {
        this.dateSubmitted = dateSubmitted;
    }

    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }
}
