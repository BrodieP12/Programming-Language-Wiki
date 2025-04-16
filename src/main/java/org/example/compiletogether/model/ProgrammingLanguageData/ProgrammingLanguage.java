package org.example.compiletogether.model.ProgrammingLanguageData;

import java.io.InputStream;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ProgrammingLanguage {
    private int languageId;
    private String language;
    private String displayName;
    private String version;
    private boolean premium;
    private Instant lastUpdated;
    private String iconData;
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
    private transient InputStream svgInputStream;
    // Making sure svgInputStream isnt serialized

    private ProgrammingLanguageAlias[] languageAliases;
    private List<BestUsedFor> bestUsedFor = new ArrayList<>();
    private List<Designer> designers = new ArrayList<>();
    private List<Developer> developers = new ArrayList<>();
    private List<FileExtensions> fileExtensions = new ArrayList<>();
    private List<ImplementedIn> implementedIn = new ArrayList<>();
    private List<Influenced> influenced = new ArrayList<>();
    private List<InfluencedBy> influencedBy = new ArrayList<>();
    private List<LanguageTypes> languageTypes = new ArrayList<>();
    private List<NamedAfter> namedAfter = new ArrayList<>();
    private List<OperatingSystem> operatingSystems = new ArrayList<>();
    private List<Paradigms> paradigms = new ArrayList<>();
    private List<ProCon> proCons = new ArrayList<>();

    public ProgrammingLanguage(int languageId,
                               String language,
                               String version,
                               boolean premium,
                               Instant lastUpdated,
                               String iconData,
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
    public void setSvgInputStream(InputStream svgInputStream) {
        this.svgInputStream = svgInputStream;
    }
    public InputStream getSvgInputStream() {
        return svgInputStream;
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
        this.language = language;
    }

    public String getDisplayName() {
        return displayName;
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

    public String getIconData() {
        return iconData;
    }

    public void setIconData(String iconData) {
        this.iconData = iconData;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getWikipediaUrl() {
        return wikipediaUrl;
    }

    public void setWikipediaUrl(String wikipediaUrl) {
        this.wikipediaUrl = wikipediaUrl;
    }

    public String getHomepageUrl() {
        return homepageUrl;
    }

    public void setHomepageUrl(String homepageUrl) {
        this.homepageUrl = homepageUrl;
    }

    public String getGithubRepoUrl() {
        return githubUrl;
    }

    public void setGithubRepoUrl(String githubUrl) {
        this.githubUrl = githubUrl;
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
        this.createdYear = createdYear;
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
        this.wikidataUrl = wikidataUrl;
    }

    public String getStackoverflowUrl() {
        return stackoverflowUrl;
    }

    public void setStackoverflowUrl(String stackoverflowUrl) {
        this.stackoverflowUrl = stackoverflowUrl;
    }

    public String getQuoraUrl() {
        return quoraUrl;
    }

    public void setQuoraUrl(String quoraUrl) {
        this.quoraUrl = quoraUrl;
    }

    public String getRedditUrl() {
        return redditUrl;
    }

    public void setRedditUrl(String redditUrl) {
        this.redditUrl = redditUrl;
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

    public List<Designer> getDesigners() {
        return designers;
    }

    public void setDesigners(List<Designer> designers) {
        this.designers = designers;
    }
    public boolean addDesigner(Designer designer) {
        for(Designer des : this.designers) {
            if(des.getName().equals(designer.getName())) {
                return false;
            }
        }
        this.designers.add(designer);
        return true;
    }

    public List<Developer> getDevelopers() {
        return developers;
    }

    public void setDevelopers(List<Developer> developers) {
        this.developers = developers;
    }
    public boolean addDeveloper(Developer developer) {
        for(Developer dev : this.developers) {
            if(dev.getName().equals(developer.getName())) {
                return false;
            }
        }
        this.developers.add(developer);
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


    public List<ImplementedIn> getImplementedIn() {
        return implementedIn;
    }

    public void setImplementedIn(List<ImplementedIn> implementedIn) {
        this.implementedIn = implementedIn;
    }

    public boolean addImplementedIn(ImplementedIn implementedIn) {
        for(ImplementedIn imp : this.implementedIn) {
            if(imp.getProgrammingLanguage().equals(implementedIn.getProgrammingLanguage())) {
                return false;
            }
        }
        this.implementedIn.add(implementedIn);
        return true;
    }

    public List<Influenced> getInfluenced() {
        return influenced;
    }

    public void setInfluenced(List<Influenced> influenced) {
        this.influenced = influenced;
    }
    public boolean addInfluenced(Influenced influenced) {
        return false;
    }

    public List<InfluencedBy> getInfluencedBy() {
        return influencedBy;
    }

    public void setInfluencedBy(List<InfluencedBy> influencedBy) {
        this.influencedBy = influencedBy;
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

    public List<NamedAfter> getNamedAfter() {
        return namedAfter;
    }

    public void setNamedAfter(List<NamedAfter> namedAfter) {
        this.namedAfter = namedAfter;
    }
    public boolean addNamedAfter(NamedAfter namedAfter) {
        for(NamedAfter na : this.namedAfter) {
            if(na.getName().equals(namedAfter.getName())) {
                return false;
            }
        }
        this.namedAfter.add(namedAfter);
        return true;
    }

    public List<OperatingSystem> getOperatingSystems() {
        return operatingSystems;
    }

    public void setOperatingSystems(List<OperatingSystem> operatingSystems) {
        this.operatingSystems = operatingSystems;
    }
    public boolean addOperatingSystem(OperatingSystem operatingSystem) {
        for(OperatingSystem os : this.operatingSystems) {
            if(os.equals(operatingSystem)) {
                return false;
            }
        }
        this.operatingSystems.add(operatingSystem);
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
}
