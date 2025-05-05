package org.example.compiletogether.model.ProgrammingLanguageData;

public class BestUsedFor {
    private String projectType;
    private String reason;

    public BestUsedFor(String projectType, String reason) {
        this.projectType = projectType;
        this.reason = reason;
    }

    public String getProjectType() {
        return projectType;
    }

    public void setProjectType(String projectType) {
        this.projectType = projectType;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
