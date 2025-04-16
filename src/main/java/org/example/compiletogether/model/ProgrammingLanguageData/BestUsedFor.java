package org.example.compiletogether.model.ProgrammingLanguageData;

public class BestUsedFor {
    private int id;
    private String projectType;
    private String reason;

    public BestUsedFor(String projectType, String reason) {
        this.id = 0;
        this.projectType = projectType;
        this.reason = reason;
    }

    public BestUsedFor(int id, String projectType, String reason) {
        this.id = id;
        this.projectType = projectType;
        this.reason = reason;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
