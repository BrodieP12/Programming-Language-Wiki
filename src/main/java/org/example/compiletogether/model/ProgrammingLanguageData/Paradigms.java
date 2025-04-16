package org.example.compiletogether.model.ProgrammingLanguageData;

public class Paradigms {
    private int id;
    private String paradigm;
    private String description;

    public Paradigms(String paradigm, String description) {
        this.id = 0;
        this.paradigm = paradigm;
        this.description = description;
    }

    public Paradigms(int id, String paradigm, String description) {
        this.id = id;
        this.paradigm = paradigm;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
