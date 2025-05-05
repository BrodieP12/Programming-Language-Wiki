package org.example.compiletogether.model.ProgrammingLanguageData;

public class Paradigms {
    private String paradigm;
    private String description;

    public Paradigms(String paradigm, String description) {
        this.paradigm = paradigm;
        this.description = description;
    }

    public String getParadigm() {
        return paradigm;
    }

    public void setParadigm(String paradigm) {
        this.paradigm = paradigm;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
