package org.example.compiletogether.model.ProgrammingLanguageData;

import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Instant;
import java.time.Year;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProgrammingLanguage {
    private String[] schemes = {"http", "https"};
    private int languageId;
    private String language;
    private String displayName;
    private String version;
    private boolean premium;
    private Instant lastUpdated;
    private String icon;
    private String description;
    private String wikipediaUrl;
    private String homepageUrl;
    private String githubUrl;
    private boolean availableForCompiler;
    private int createdYear;
    private boolean displayedOnHomepage;
    private String wikidataUrl;
    private String stackoverflowUrl;
    private String quoraUrl;
    private String redditUrl;
    private String[] aliases;

    private ProgrammingLanguageAlias[] languageAliases;
    private List<BestUsedFor> bestUsedFor = new ArrayList<>();
    private List<FileExtensions> fileExtensions = new ArrayList<>();
    private List<LanguageTypes> languageTypes = new ArrayList<>();
    private List<Paradigms> paradigms = new ArrayList<>();
    private List<ProCon> proCons = new ArrayList<>();

    public ProgrammingLanguage() {}

    public ProgrammingLanguage(int languageId,
                               String language,
                               String version,
                               boolean premium,
                               Instant lastUpdated,
                               String icon,
                               String description,
                               String wikipediaUrl,
                               String homepageUrl,
                               String githubUrl,
                               boolean availableForCompiler,
                               int createdYear,
                               boolean displayedOnHomepage,
                               String wikidataUrl,
                               String stackoverflowUrl,
                               String quoraUrl,
                               String redditUrl,
                               String displayName
    ) {
        this.languageId = languageId;
        this.language = language;
        if(displayName == null || displayName.isEmpty()) {
            this.displayName = language.substring(0, 1).toUpperCase() + language.substring(1);
        } else {
            this.displayName = displayName;
        }
        this.version = version;
        this.premium = premium;
        this.lastUpdated = lastUpdated;
        this.icon = icon;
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

    public int getLanguageId() {
        return languageId;
    }

    public void setLanguageId(int languageId) {
        this.languageId = languageId;
    }

    public String getLanguageName() {
        return language;
    }

    public void setLanguageName(String language) {
        if(language == null || language.strip().length() == 0) {
            throw new IllegalArgumentException("Language Name is required");
        }
        this.language = language;
    }

    public String getDisplayName() {
        if(displayName == null || displayName == "" || displayName.trim().length() == 0) {
            return language;
        } else {
            return displayName;
        }
    }
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public boolean isPremium() {
        return premium;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }

    public Instant getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(Instant lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String iconData) {
        if(iconData.isEmpty() == true){
            this.icon = iconData;
            return;
        }
        if(isValidURL(iconData)){
            this.icon = iconData;
        } else {
            throw new IllegalArgumentException("Icon URL is invalid");
        }
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if(description == null || description.strip().length() == 0) {
            throw new IllegalArgumentException("Description is required");
        }
        this.description = description;
    }

    public String getWikipediaUrl() {
        return wikipediaUrl;
    }

    public void setWikipediaUrl(String wikipediaUrl) {
        if(wikipediaUrl.isEmpty() == true){
            this.wikidataUrl = wikipediaUrl;
            return;
        }
        if(isValidURL(wikipediaUrl)) {
            this.wikipediaUrl = wikipediaUrl;
        } else {
            throw new IllegalArgumentException("Wikipedia URL is invalid");
        }
    }

    public String getHomepageUrl() {
        return homepageUrl;
    }

    public void setHomepageUrl(String homepageUrl) {
        if(homepageUrl.isEmpty() == true){
            this.homepageUrl = homepageUrl;
            return;
        }
        if(isValidURL(homepageUrl)) {
            this.homepageUrl = homepageUrl;
        } else {
            throw new IllegalArgumentException("Homepage URL is invalid");
        }
    }

    public String getGithubRepoUrl() {
        return githubUrl;
    }

    public void setGithubRepoUrl(String githubUrl) {
        if(githubUrl.isEmpty() == true){
            this.githubUrl = githubUrl;
            return;
        }
        if(isValidURL(githubUrl)) {
            this.githubUrl = githubUrl;
        } else {
            throw new IllegalArgumentException("Github URL is invalid");
        }
    }

    public boolean isAvailableForCompiler() {
        return availableForCompiler;
    }

    public void setAvailableForCompiler(boolean availableForCompiler) {
        this.availableForCompiler = availableForCompiler;
    }

    public int getCreatedYear() {
        return createdYear;
    }

    public void setCreatedYear(int createdYear) {
        int currentYear = Year.now().getValue();
        if(createdYear > currentYear) {
            throw new IllegalArgumentException("Created year must be in the past");
        } else {
            this.createdYear = createdYear;
        }
    }

    public boolean isDisplayedOnHomepage() {
        return displayedOnHomepage;
    }

    public void setDisplayedOnHomepage(boolean displayedOnHomepage) {
        this.displayedOnHomepage = displayedOnHomepage;
    }

    public String getWikidataUrl() {
        return wikidataUrl;
    }

    public void setWikidataUrl(String wikidataUrl) {
        if(wikidataUrl.isEmpty() == true){
            this.wikidataUrl = wikidataUrl;
            return;
        }
        if(isValidURL(wikidataUrl)) {
            this.wikidataUrl = wikidataUrl;
        } else {
            throw new IllegalArgumentException("Wikidata URL is invalid");
        }
    }

    public String getStackoverflowUrl() {
        return stackoverflowUrl;
    }

    public void setStackoverflowUrl(String stackoverflowUrl) {
        if(stackoverflowUrl.isEmpty() == true){
            this.stackoverflowUrl = stackoverflowUrl;
            return;
        }
        if(isValidURL(stackoverflowUrl)) {
            this.stackoverflowUrl = stackoverflowUrl;
        } else {
            throw new IllegalArgumentException("Stack Overflow URL is invalid");
        }
    }

    public String getQuoraUrl() {
        return quoraUrl;
    }

    public void setQuoraUrl(String quoraUrl) {
        if(quoraUrl.isEmpty() == true){
            this.quoraUrl = quoraUrl;
            return;
        }
        if(isValidURL(quoraUrl)) {
            this.quoraUrl = quoraUrl;
        } else {
            throw new IllegalArgumentException("Quora URL is invalid");
        }
    }

    public String getRedditUrl() {
        return redditUrl;
    }

    public void setRedditUrl(String redditUrl) {
        if(redditUrl.isEmpty() == true){
            this.redditUrl = redditUrl;
            return;
        }
        if(isValidURL(redditUrl)) {
            this.redditUrl = redditUrl;
        } else {
            throw new IllegalArgumentException("Reddit URL is invalid");
        }
    }

    public boolean isValidURL(String url) {
        try {
            new URL(url).toURI();
        } catch (MalformedURLException | URISyntaxException e) {
            return false;
        }

        return true;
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



    public List<BestUsedFor> getBestUsedFor() {
        return bestUsedFor;
    }

    public void setBestUsedFor(List<BestUsedFor> bestUsedFor) {
        this.bestUsedFor = bestUsedFor;
    }
    public boolean addBestUsedFor(BestUsedFor bestUsedFor) {
        for(BestUsedFor buf : this.bestUsedFor) {
            if(buf.getProjectType().equals(bestUsedFor.getProjectType()) && buf.getReason().equals(bestUsedFor.getReason())) {
                return false;
            }
        }
        this.bestUsedFor.add(bestUsedFor);
        return true;
    }

    public List<FileExtensions> getFileExtensions() {
        return fileExtensions;
    }

    public void setFileExtensions(List<FileExtensions> fileExtensions) {
        this.fileExtensions = fileExtensions;
    }
    public boolean addFileExtensions(FileExtensions fileExtensions) {
        for(FileExtensions fex : this.fileExtensions) {
            if(fex.getFileExtension().equals(fileExtensions.getFileExtension())) {
                return false;
            }
        }
        this.fileExtensions.add(fileExtensions);
        return true;
    }

    public List<LanguageTypes> getLanguageTypes() {
        return languageTypes;
    }

    public void setLanguageTypes(List<LanguageTypes> languageTypes) {
        this.languageTypes = languageTypes;
    }

    public boolean addLanguageTypes(LanguageTypes languageTypes) {
        for(LanguageTypes langType : this.languageTypes) {
            if(langType.getType().equals(languageTypes.getType())) {
                return false;
            }
        }
        this.languageTypes.add(languageTypes);
        return true;
    }

    public List<Paradigms> getParadigms() {
        return paradigms;
    }

    public void setParadigms(List<Paradigms> paradigms) {
        this.paradigms = paradigms;
    }
    public boolean addParadigms(Paradigms paradigms) {
        for(Paradigms par : this.paradigms) {
            if(par.getParadigm().equals(paradigms.getParadigm())) {
                return false;
            }
        }
        this.paradigms.add(paradigms);
        return true;
    }

    public List<ProCon> getProCons() {
        return proCons;
    }

    public void setProCons(List<ProCon> proCons) {
        this.proCons = proCons;
    }
    public boolean addProCon(ProCon proCon) {
        for(ProCon pc : this.proCons) {
            if(pc.isPro() == proCon.isPro() && pc.getReason().equals(proCon.getReason())) {
                return false;
            }
        }
        this.proCons.add(proCon);
        return true;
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

    public void addAlias(ProgrammingLanguageAlias alias) {
        if (languageAliases == null) {
            languageAliases = new ProgrammingLanguageAlias[0];
        }
        ProgrammingLanguageAlias[] newAliases = new ProgrammingLanguageAlias[languageAliases.length + 1];
        System.arraycopy(languageAliases, 0, newAliases, 0, languageAliases.length);
        newAliases[languageAliases.length] = alias;
        languageAliases = newAliases;
    }
}
