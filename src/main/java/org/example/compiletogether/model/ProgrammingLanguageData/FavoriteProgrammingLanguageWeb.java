package org.example.compiletogether.model.ProgrammingLanguageData;

import java.util.HashSet;
import java.util.Set;

public class FavoriteProgrammingLanguageWeb {
    private Set<ProgrammingLanguage> favorites;
    public FavoriteProgrammingLanguageWeb() {
        favorites = new HashSet<>();
    }

    public void addFavoriteProgrammingLanguage(ProgrammingLanguage lang) {
        favorites.add(lang);
    }
    public void deleteFavoriteProgrammingLanguage(ProgrammingLanguage lang) {
        favorites.remove(lang);
    }
    public Set<ProgrammingLanguage> getFavoriteProgrammingLanguages() {
        return favorites;
    }
    public boolean hasFavoriteProgrammingLanguage(int languageId) {
        return favorites.stream().anyMatch(lang -> lang.getLanguageId() == languageId);
    }
}
