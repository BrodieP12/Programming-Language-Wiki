package org.example.compiletogether.model.ProgrammingLanguageData;

public class OperatingSystem {
    private int id;
    private String operatingSystem;

    public OperatingSystem(String operatingSystem) {
        this.id = 0;
        this.operatingSystem = operatingSystem;
    }

    public OperatingSystem(int id, String operatingSystem) {
        this.id = id;
        this.operatingSystem = operatingSystem;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

}
