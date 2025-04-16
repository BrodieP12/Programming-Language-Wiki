package org.example.compiletogether.model.ProgrammingLanguageData;

import java.time.Instant;


// Data Transfer Object
public class ProgrammingLanguageDTO {
    public int languageId;
    public String language;
    public String displayName;
    public String version;
    public boolean premium;
    public String lastUpdated;
    public String iconData;
    public String description;
    public String wikipediaUrl;
    public String homepageUrl;
    public String githubUrl;
    public boolean availableForCompiler;
    public int createdYear;
    public boolean displayedOnHomepage;
    public String wikidataUrl;
    public String stackoverflowUrl;
    public String quoraUrl;
    public String redditUrl;

    public ProgrammingLanguageDTO(int languageId, String language, String displayName, String version, Boolean premium, String lastUpdated, String iconData, String description, String wikipediaUrl, String homepageUrl, String githubUrl, Boolean availableForCompiler, int createdYear, boolean displayedOnHomepage, String wikidataUrl, String stackoverflowUrl, String quoraUrl, String redditUrl) {
        this.languageId = languageId;
        this.language = language;
        this.displayName = displayName;
        this.version = version;
        this.premium = premium;
        this.lastUpdated = lastUpdated;
        this.iconData = iconData;
        this.description = description;
        this.wikipediaUrl = wikipediaUrl;
        this.homepageUrl = homepageUrl;
        this.githubUrl = githubUrl;
        this.availableForCompiler = availableForCompiler;
        this.createdYear = createdYear;
        this.displayedOnHomepage = displayedOnHomepage;
        this.wikidataUrl = wikidataUrl;
        this.stackoverflowUrl = stackoverflowUrl;
        this.quoraUrl = quoraUrl;
        this.redditUrl = redditUrl;
    }
}
