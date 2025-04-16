package org.example.compiletogether.model.ProgrammingLanguageData;

public class ImplementedIn {
    private int id;
    private ProgrammingLanguage programmingLanguage;

    public ImplementedIn(ProgrammingLanguage programmingLanguage) {
        this.id = 0;
        this.programmingLanguage = programmingLanguage;
    }

    public ImplementedIn(int id, ProgrammingLanguage programmingLanguage) {
        this.id = id;
        this.programmingLanguage = programmingLanguage;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ProgrammingLanguage getProgrammingLanguage() {
        return programmingLanguage;
    }

    public void setProgrammingLanguage(ProgrammingLanguage programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }
}
