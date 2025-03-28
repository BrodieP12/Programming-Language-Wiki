package org.example.compiletogether.model.project;

import java.util.Arrays;

public class ProgrammingLanguage {
    private int languageId;
    private String language;
    private String version;
    private String[] aliases;
    private ProgrammingLanguageAlias[] languageAliases;

    public ProgrammingLanguage(int languageId, String language, String version) {
        this.languageId = languageId;
        this.language = language;
        this.version = version;
    }

    public int getLanguageId() {
        return languageId;
    }

    public void setLanguageId(int languageId) {
        this.languageId = languageId;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String[] getAliases() {
        return aliases;
    }

    public void setAliases(String[] aliases) {
        this.aliases = aliases;
    }

    public ProgrammingLanguageAlias[] getLanguageAliases() {
        return languageAliases;
    }

    public void setLanguageAliases(ProgrammingLanguageAlias[] languageAliases) {
        this.languageAliases = languageAliases;
    }

    @Override
    public String toString() {
        return "ProgrammingLanguage{" +
                "languageId=" + languageId +
                ", language='" + language + '\'' +
                ", version='" + version + '\'' +
                ", aliases=" + Arrays.toString(aliases) +
                ", languageAliases=" + Arrays.toString(languageAliases) +
                '}';
    }

    public class ProgrammingLanguageDBAPI {
        public ProgrammingLanguage[] results;
    }
}
