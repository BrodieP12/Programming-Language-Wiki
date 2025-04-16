package org.example.compiletogether.model.ProgrammingLanguageData;

public class Developer {
    private int id;
    private String name;

    public Developer(String name) {
        this.id = 0;
        this.name = name;
    }

    public Developer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
