package org.example.compiletogether.model.ProgrammingLanguageData;

public class ProgrammingLanguageAlias {
    private int alias_id;
    private int language_id;
    private String alias;

    ProgrammingLanguageAlias() {
    }
    public ProgrammingLanguageAlias(int alias_id, int language_id, String alias) {
        this.alias_id = alias_id;
        this.language_id = language_id;
        this.alias = alias;
    }

    @Override
    public String toString() {
        return "ProgrammingLanguageAlias{" +
                "alias='" + alias + '\'' +
                '}';
    }

    public int getAlias_id() {
        return alias_id;
    }

    public void setAlias_id(int alias_id) {
        this.alias_id = alias_id;
    }

    public int getLanguage_id() {
        return language_id;
    }

    public void setLanguage_id(int language_id) {
        this.language_id = language_id;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }



}
