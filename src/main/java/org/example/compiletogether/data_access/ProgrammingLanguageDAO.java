package org.example.compiletogether.data_access;

import okhttp3.Call;
import okhttp3.OkHttpClient;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguageAlias;
import org.example.compiletogether.model.ProgrammingLanguageData.BestUsedFor;
import org.example.compiletogether.model.ProgrammingLanguageData.FileExtensions;
import org.example.compiletogether.model.ProgrammingLanguageData.LanguageTypes;
import org.example.compiletogether.model.ProgrammingLanguageData.Paradigms;
import org.example.compiletogether.model.ProgrammingLanguageData.ProCon;
import org.example.shared.HTMLFormatting;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

import static org.example.shared.MySQL_Connect.getConnection;

public class ProgrammingLanguageDAO {
    private static OkHttpClient client = new OkHttpClient();

    public static void main(String[] args) {
        ProgrammingLanguage pl = retrieveProgrammingLanguageFromDBbyID(1);
        System.out.println(pl);
    }

    public static ProgrammingLanguage retrieveProgrammingLanguageFromDBbyID(int languageID) {
        ProgrammingLanguage programmingLanguage = null;
        Connection connection = null;

        try {
            connection = getConnection();
            // Retrieve basic language information
            CallableStatement statement = connection.prepareCall("{CALL sp_get_programming_language_by_id(?)}");
            statement.setInt(1, languageID);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("language_id");
                String languageName = rs.getString("language_name");
                String version = rs.getString("version");
                boolean premium = rs.getBoolean("premium");
                Instant lastUpdated = rs.getTimestamp("last_updated").toInstant();
                String icon = rs.getString("icon");
                String description = rs.getString("description");
                String wikipediaUrl = rs.getString("wikipedia_url");
                String homepageUrl = rs.getString("homepage");
                String githubRepoUrl = rs.getString("github_repo_url");
                boolean availableForCompiler = rs.getBoolean("available_for_compiler");
                int createdYear = rs.getInt("created_year");
                boolean displayedOnHomepage = rs.getBoolean("displayed_on_homepage");
                String wikidataUrl = rs.getString("wikidata_url");
                String stackoverflowUrl = rs.getString("stackoverflow_url");
                String quoraUrl = rs.getString("quora_url");
                String redditUrl = rs.getString("reddit_url");
                String displayName = rs.getString("display_name");

                programmingLanguage = new ProgrammingLanguage(
                        id, HTMLFormatting.escapeXML(languageName), HTMLFormatting.escapeXML(version), premium, lastUpdated, HTMLFormatting.escapeXML(icon),
                        HTMLFormatting.escapeXML(description), HTMLFormatting.escapeXML(wikipediaUrl), HTMLFormatting.escapeXML(homepageUrl), HTMLFormatting.escapeXML(githubRepoUrl),
                        availableForCompiler, createdYear, displayedOnHomepage,
                        HTMLFormatting.escapeXML(wikidataUrl), HTMLFormatting.escapeXML(stackoverflowUrl), HTMLFormatting.escapeXML(quoraUrl), HTMLFormatting.escapeXML(redditUrl), HTMLFormatting.escapeXML(displayName)
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }
        return programmingLanguage;
    }

    public static ProgrammingLanguage retrieveProgrammingLanguageFromDBbyIDWithAllDetails(int languageID) {
        ProgrammingLanguage programmingLanguage = null;
        Connection connection = null;
        
        try {
            connection = getConnection();
            // Retrieve basic language information
            CallableStatement statement = connection.prepareCall("{CALL sp_get_programming_language_by_id(?)}");
            statement.setInt(1, languageID);
            ResultSet rs = statement.executeQuery();

            if(rs.next()) {
                int id = rs.getInt("language_id");
                String languageName = rs.getString("language_name");
                String version = rs.getString("version");
                boolean premium = rs.getBoolean("premium");
                Instant lastUpdated = rs.getTimestamp("last_updated").toInstant();
                String icon = rs.getString("icon");
                String description = rs.getString("description");
                String wikipediaUrl = rs.getString("wikipedia_url");
                String homepageUrl = rs.getString("homepage");
                String githubRepoUrl = rs.getString("github_repo_url");
                boolean availableForCompiler = rs.getBoolean("available_for_compiler");
                int createdYear = rs.getInt("created_year");
                boolean displayedOnHomepage = rs.getBoolean("displayed_on_homepage");
                String wikidataUrl = rs.getString("wikidata_url");
                String stackoverflowUrl = rs.getString("stackoverflow_url");
                String quoraUrl = rs.getString("quora_url");
                String redditUrl = rs.getString("reddit_url");
                String displayName = rs.getString("display_name");

                programmingLanguage = new ProgrammingLanguage(
                        id, HTMLFormatting.escapeXML(languageName), HTMLFormatting.escapeXML(version), premium, lastUpdated, HTMLFormatting.escapeXML(icon),
                        HTMLFormatting.escapeXML(description), HTMLFormatting.escapeXML(wikipediaUrl), HTMLFormatting.escapeXML(homepageUrl), HTMLFormatting.escapeXML(githubRepoUrl),
                        availableForCompiler, createdYear, displayedOnHomepage,
                        HTMLFormatting.escapeXML(wikidataUrl), HTMLFormatting.escapeXML(stackoverflowUrl), HTMLFormatting.escapeXML(quoraUrl), HTMLFormatting.escapeXML(redditUrl), HTMLFormatting.escapeXML(displayName)
                );
                
                // Now fetch all related data
                // 1. Fetch aliases
                try (CallableStatement aliasStmt = connection.prepareCall("{CALL sp_get_programming_language_alias(?)}")) {
                    aliasStmt.setInt(1, id);
                    try (ResultSet aliasRs = aliasStmt.executeQuery()) {
                        while (aliasRs.next()) {
                            String alias = aliasRs.getString("alias");
                            programmingLanguage.addAlias(new ProgrammingLanguageAlias(HTMLFormatting.escapeXML(alias)));
                        }
                    }
                }

                // 2. Fetch best‐used‐for
                try (CallableStatement bufStmt = connection.prepareCall("{CALL sp_get_best_used_for_by_language(?)}")) {
                    bufStmt.setInt(1, id);
                    try (ResultSet bufRs = bufStmt.executeQuery()) {
                        while (bufRs.next()) {
                            String project = bufRs.getString("project");
                            String reason  = bufRs.getString("reason");
                            programmingLanguage.addBestUsedFor(new BestUsedFor(HTMLFormatting.escapeXML(project), HTMLFormatting.escapeXML(reason)));
                        }
                    }
                }

                // 3. Fetch file extensions
                try (CallableStatement feStmt = connection.prepareCall("{CALL sp_get_file_extensions_by_language(?)}")) {
                    feStmt.setInt(1, id);
                    try (ResultSet feRs = feStmt.executeQuery()) {
                        while (feRs.next()) {
                            String fileExt = feRs.getString("file_extension");
                            programmingLanguage.addFileExtensions(new FileExtensions(HTMLFormatting.escapeXML(fileExt)));
                        }
                    }
                }

                // 4. Fetch language types
                try (CallableStatement ltStmt = connection.prepareCall("{CALL sp_get_language_types_by_language(?)}")) {
                    ltStmt.setInt(1, id);
                    try (ResultSet ltRs = ltStmt.executeQuery()) {
                        while (ltRs.next()) {
                            String type     = ltRs.getString("type");
                            String typeDesc = ltRs.getString("description");
                            programmingLanguage.addLanguageTypes(new LanguageTypes(HTMLFormatting.escapeXML(type), HTMLFormatting.escapeXML(typeDesc)));
                        }
                    }
                }

                // 5. Fetch paradigms
                try (CallableStatement pjStmt = connection.prepareCall("{CALL sp_get_paradigms_by_language(?)}")) {
                    pjStmt.setInt(1, id);
                    try (ResultSet pjRs = pjStmt.executeQuery()) {
                        while (pjRs.next()) {
                            String paradigm     = pjRs.getString("paradigm");
                            String paradigmDesc = pjRs.getString("description");
                            programmingLanguage.addParadigms(new Paradigms(HTMLFormatting.escapeXML(paradigm), HTMLFormatting.escapeXML(paradigmDesc)));
                        }
                    }
                }

                // 6. Fetch pros and cons
                try (CallableStatement pcStmt = connection.prepareCall("{CALL sp_get_pro_con_by_language(?)}")) {
                    pcStmt.setInt(1, id);
                    try (ResultSet pcRs = pcStmt.executeQuery()) {
                        while (pcRs.next()) {
                            boolean isPro   = pcRs.getBoolean("procon");
                            String  reason  = pcRs.getString("reason");
                            programmingLanguage.addProCon(new ProCon(isPro, HTMLFormatting.escapeXML(reason)));
                        }
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    System.out.println("Error closing connection: " + e.getMessage());
                }
            }
        }

        return programmingLanguage;
    }

    public static List<String> getAllParadigms(){
        List<String> p = new ArrayList<>();
        try{
            Connection connection = getConnection();
            CallableStatement statement = connection.prepareCall("{CALL sp_get_all_programming_paradigms()}");
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                p.add(HTMLFormatting.escapeXML(rs.getString("paradigm")));
            }
        } catch (SQLException e){
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }
        return p;
    }

    public static int countLanguagesForParadigm(String paradigm){
        int count = 0;
        try{
            Connection connection = null;
            connection = getConnection();
            CallableStatement statement = connection.prepareCall("{CALL sp_count_languages_for_paradigm(?)}");
            statement.setString(1, paradigm);
            ResultSet rs = statement.executeQuery();

            if(rs.next()) {
                count = rs.getInt("total_languages");
            }
        } catch(SQLException e){
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }
        return count;
    }

    public static boolean deleteProgrammingLanguage(int languageId) {
        try (Connection connection = getConnection();
             CallableStatement statement = connection.prepareCall("{CALL sp_delete_programming_language(?)}")) {

            statement.setInt(1, languageId);

            int rowsAffected = statement.executeUpdate();
            return rowsAffected == 1;

        } catch (SQLException e) {
            throw new RuntimeException("Database query failed during delete: " + e.getMessage(), e);
        }
    }

    public static boolean editProgrammingLanguage(int p_language_id, ProgrammingLanguage newPl) {
        try (Connection connection = getConnection()) {
            StringBuilder callSqlBuilder = new StringBuilder("{CALL sp_edit_programming_language(");
            for (int i = 0; i < 17; i++) {
                callSqlBuilder.append("?");
                if (i < 16) {
                    callSqlBuilder.append(",");
                }
            }
            callSqlBuilder.append(")}");
            String callSql = callSqlBuilder.toString();
            CallableStatement statement = connection.prepareCall(callSql);

            statement.setInt(1, p_language_id);

            statement.setString(2, newPl.getLanguageName());
            statement.setString(3, newPl.getVersion());
            statement.setBoolean(4, newPl.isPremium()); // Assuming you want to use the value from newPl
            statement.setString(5, newPl.getIcon());
            statement.setString(6, newPl.getDescription());
            statement.setString(7, newPl.getWikipediaUrl());
            statement.setString(8, newPl.getHomepageUrl());
            statement.setString(9, newPl.getGithubRepoUrl());
            statement.setBoolean(10, newPl.isAvailableForCompiler());
            statement.setInt(11, newPl.getCreatedYear());
            statement.setBoolean(12, newPl.isDisplayedOnHomepage()); // Assuming you want to use the value from newPl
            statement.setString(13, newPl.getWikidataUrl());
            statement.setString(14, newPl.getStackoverflowUrl());
            statement.setString(15, newPl.getQuoraUrl());
            statement.setString(16, newPl.getRedditUrl());
            statement.setString(17, newPl.getDisplayName());

            // Output parameter for status
            int rowsAffected = statement.executeUpdate();
            return rowsAffected == 1;

        } catch (SQLException e) {
            throw new RuntimeException("Database query failed during edit: " + e.getMessage(), e);
        }
    }

    public static boolean countLanguagesWithNameAndID(int languageId, String name) {
        int count = 0;
        try(Connection connection = getConnection()){
            CallableStatement statement = connection.prepareCall("{CALL sp_does_language_exist_with_name_and_id(?,?)}");
            statement.setInt(1, languageId);
            statement.setString(2, name);
            ResultSet rs = statement.executeQuery();

            if(rs.next()) {
                count = rs.getInt("total");
            }
        } catch(SQLException ex){
            throw new RuntimeException("Database query failed: " + ex.getMessage(), ex);
        }
        return count >= 1;
    }

    public static boolean addProgrammingLanguage(ProgrammingLanguage pl){
        try(Connection connection = getConnection()){
            CallableStatement statement = connection.prepareCall("{CALL sp_create_programming_language(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
            statement.setString(1, pl.getLanguageName());
            statement.setString(2, pl.getVersion());
            statement.setBoolean(3,  false);
            statement.setString(4, pl.getIcon());
            statement.setString(5, pl.getDescription());
            statement.setString(6, pl.getWikipediaUrl());
            statement.setString(7, pl.getHomepageUrl());
            statement.setString(8, pl.getGithubRepoUrl());
            statement.setBoolean(9, pl.isAvailableForCompiler());
            statement.setInt(10, pl.getCreatedYear());
            statement.setBoolean(11, false);
            statement.setString(12, pl.getWikidataUrl());
            statement.setString(13, pl.getStackoverflowUrl());
            statement.setString(14, pl.getQuoraUrl());
            statement.setString(15, pl.getRedditUrl());
            statement.setString(16, pl.getDisplayName());
            int rowsAffected = statement.executeUpdate();
            return rowsAffected == 1;
        } catch (SQLException e){
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }
    }

    public static List<ProgrammingLanguage> getLanguagesForParadigm(int limit, int offset, String paradigm) {
        List<ProgrammingLanguage> langs = new ArrayList<>();

        try (Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{CALL sp_get_languages_for_paradigm(?,?,?)}");
            statement.setInt(1, limit);
            statement.setInt(2, offset);
            statement.setString(3, paradigm);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("language_id");
                String languageName = rs.getString("language_name");
                String version = rs.getString("version");
                boolean premium = rs.getBoolean("premium");
                Instant lastUpdated = rs.getTimestamp("last_updated").toInstant();
                String icon = rs.getString("icon");
                String description = rs.getString("description");
                String wikipediaUrl = rs.getString("wikipedia_url");
                String homepageUrl = rs.getString("homepage");
                String githubRepoUrl = rs.getString("github_repo_url");
                boolean availableForCompiler = rs.getBoolean("available_for_compiler");
                int createdYear = rs.getInt("created_year");
                boolean displayedOnHomepage = rs.getBoolean("displayed_on_homepage");
                String wikidataUrl = rs.getString("wikidata_url");
                String stackoverflowUrl = rs.getString("stackoverflow_url");
                String quoraUrl = rs.getString("quora_url");
                String redditUrl = rs.getString("reddit_url");
                String displayName = rs.getString("display_name");

                langs.add(new ProgrammingLanguage(
                        id, HTMLFormatting.escapeXML(languageName), HTMLFormatting.escapeXML(version), premium, lastUpdated, icon,
                        HTMLFormatting.escapeXML(description), HTMLFormatting.escapeXML(wikipediaUrl), HTMLFormatting.escapeXML(homepageUrl), HTMLFormatting.escapeXML(githubRepoUrl),
                        availableForCompiler, createdYear, displayedOnHomepage,
                        HTMLFormatting.escapeXML(wikidataUrl), HTMLFormatting.escapeXML(stackoverflowUrl), HTMLFormatting.escapeXML(quoraUrl), HTMLFormatting.escapeXML(redditUrl), HTMLFormatting.escapeXML(displayName)
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }
        return langs;
    }
    public static List<ProgrammingLanguage> getLimitedProgrammingLanguages(int limit, int offset) {
        List<ProgrammingLanguage> langs = new ArrayList<>();

        try (Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{CALL sp_get_limited_programming_languages(?,?)}");
            statement.setInt(1, limit);
            statement.setInt(2, offset);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("language_id");
                String languageName = rs.getString("language_name");
                String version = rs.getString("version");
                boolean premium = rs.getBoolean("premium");
                Instant lastUpdated = rs.getTimestamp("last_updated").toInstant();
                String icon = rs.getString("icon");
                String description = rs.getString("description");
                String wikipediaUrl = rs.getString("wikipedia_url");
                String homepageUrl = rs.getString("homepage");
                String githubRepoUrl = rs.getString("github_repo_url");
                boolean availableForCompiler = rs.getBoolean("available_for_compiler");
                int createdYear = rs.getInt("created_year");
                boolean displayedOnHomepage = rs.getBoolean("displayed_on_homepage");
                String wikidataUrl = rs.getString("wikidata_url");
                String stackoverflowUrl = rs.getString("stackoverflow_url");
                String quoraUrl = rs.getString("quora_url");
                String redditUrl = rs.getString("reddit_url");
                String displayName = rs.getString("display_name");

                langs.add(new ProgrammingLanguage(
                        id, HTMLFormatting.escapeXML(languageName), HTMLFormatting.escapeXML(version), premium, lastUpdated, icon,
                        HTMLFormatting.escapeXML(description), HTMLFormatting.escapeXML(wikipediaUrl), HTMLFormatting.escapeXML(homepageUrl), HTMLFormatting.escapeXML(githubRepoUrl),
                        availableForCompiler, createdYear, displayedOnHomepage,
                        HTMLFormatting.escapeXML(wikidataUrl), HTMLFormatting.escapeXML(stackoverflowUrl), HTMLFormatting.escapeXML(quoraUrl), HTMLFormatting.escapeXML(redditUrl), HTMLFormatting.escapeXML(displayName)
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }
        return langs;
    }

    public static List<String> getAllLanguageTypes(){
        List<String> lt = new ArrayList<>();
        try{
            Connection connection = getConnection();
            CallableStatement statement = connection.prepareCall("{CALL sp_get_all_language_types()}");
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                lt.add(HTMLFormatting.escapeXML(rs.getString("type")));
            }
        } catch (SQLException e){
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }
        return lt;
    }

    public static int countLanguagesForType(String type){
        int count = 0;
        try{
            Connection connection = null;
            connection = getConnection();
            CallableStatement statement = connection.prepareCall("{CALL sp_count_languages_for_type(?)}");
            statement.setString(1, type);
            ResultSet rs = statement.executeQuery();

            if(rs.next()) {
                count = rs.getInt("total_languages");
            }
        } catch(SQLException e){
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }
        return count;
    }

    public static List<ProgrammingLanguage> getLanguagesForType(int limit, int offset, String type) {
        List<ProgrammingLanguage> langs = new ArrayList<>();

        try (Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{CALL sp_get_languages_for_type(?,?,?)}");
            statement.setInt(1, limit);
            statement.setInt(2, offset);
            statement.setString(3, type);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("language_id");
                String languageName = rs.getString("language_name");
                String version = rs.getString("version");
                boolean premium = rs.getBoolean("premium");
                Instant lastUpdated = rs.getTimestamp("last_updated").toInstant();
                String icon = rs.getString("icon");
                String description = rs.getString("description");
                String wikipediaUrl = rs.getString("wikipedia_url");
                String homepageUrl = rs.getString("homepage");
                String githubRepoUrl = rs.getString("github_repo_url");
                boolean availableForCompiler = rs.getBoolean("available_for_compiler");
                int createdYear = rs.getInt("created_year");
                boolean displayedOnHomepage = rs.getBoolean("displayed_on_homepage");
                String wikidataUrl = rs.getString("wikidata_url");
                String stackoverflowUrl = rs.getString("stackoverflow_url");
                String quoraUrl = rs.getString("quora_url");
                String redditUrl = rs.getString("reddit_url");
                String displayName = rs.getString("display_name");

                langs.add(new ProgrammingLanguage(
                        id, HTMLFormatting.escapeXML(languageName), HTMLFormatting.escapeXML(version), premium, lastUpdated, icon,
                        HTMLFormatting.escapeXML(description), HTMLFormatting.escapeXML(wikipediaUrl), HTMLFormatting.escapeXML(homepageUrl), HTMLFormatting.escapeXML(githubRepoUrl),
                        availableForCompiler, createdYear, displayedOnHomepage,
                        HTMLFormatting.escapeXML(wikidataUrl), HTMLFormatting.escapeXML(stackoverflowUrl), HTMLFormatting.escapeXML(quoraUrl), HTMLFormatting.escapeXML(redditUrl), HTMLFormatting.escapeXML(displayName)
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }

        return langs;
    }

    //
    // sp_get_languages_for_paradigm
    // sp_get_all_best_used_for
    public static List<String> getAllBestUsedFor(){
        List<String> buf = new ArrayList<>();
        try{
            Connection connection = getConnection();
            CallableStatement statement = connection.prepareCall("{CALL sp_get_all_best_used_for()}");
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                buf.add(HTMLFormatting.escapeXML(rs.getString("project")));
            }
        } catch (SQLException e){
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }
        return buf;
    }

    public static int countAllLanguagesByBestUsedFor(String project){
        int count = 0;
        try{
            Connection connection = null;
            connection = getConnection();
            CallableStatement statement = connection.prepareCall("{CALL sp_count_all_languages_by_best_used_for(?)}");
            statement.setString(1, project);
            ResultSet rs = statement.executeQuery();

            if(rs.next()) {
                count = rs.getInt("total_languages");
            }
        } catch(SQLException e){
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }
        return count;
    }

    public static List<ProgrammingLanguage> getAllLanguagesByBestUsedFor(int limit, int offset, String project) {
        List<ProgrammingLanguage> langs = new ArrayList<>();

        try (Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{CALL sp_get_all_languages_by_best_used_for(?,?,?)}");
            statement.setInt(1, limit);
            statement.setInt(2, offset);
            statement.setString(3, project);
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("language_id");
                String languageName = rs.getString("language_name");
                String version = rs.getString("version");
                boolean premium = rs.getBoolean("premium");
                Instant lastUpdated = rs.getTimestamp("last_updated").toInstant();
                String icon = rs.getString("icon");
                String description = rs.getString("description");
                String wikipediaUrl = rs.getString("wikipedia_url");
                String homepageUrl = rs.getString("homepage");
                String githubRepoUrl = rs.getString("github_repo_url");
                boolean availableForCompiler = rs.getBoolean("available_for_compiler");
                int createdYear = rs.getInt("created_year");
                boolean displayedOnHomepage = rs.getBoolean("displayed_on_homepage");
                String wikidataUrl = rs.getString("wikidata_url");
                String stackoverflowUrl = rs.getString("stackoverflow_url");
                String quoraUrl = rs.getString("quora_url");
                String redditUrl = rs.getString("reddit_url");
                String displayName = rs.getString("display_name");

                langs.add(new ProgrammingLanguage(
                        id, HTMLFormatting.escapeXML(languageName), HTMLFormatting.escapeXML(version), premium, lastUpdated, icon,
                        HTMLFormatting.escapeXML(description), HTMLFormatting.escapeXML(wikipediaUrl), HTMLFormatting.escapeXML(homepageUrl), HTMLFormatting.escapeXML(githubRepoUrl),
                        availableForCompiler, createdYear, displayedOnHomepage,
                        HTMLFormatting.escapeXML(wikidataUrl), HTMLFormatting.escapeXML(stackoverflowUrl), HTMLFormatting.escapeXML(quoraUrl), HTMLFormatting.escapeXML(redditUrl), HTMLFormatting.escapeXML(displayName)
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }
        return langs;
    }

    public static int getProgrammingLanguageCount(){
        int count = 0;
        try{
            Connection connection = null;
            connection = getConnection();
            CallableStatement statement = connection.prepareCall("{CALL sp_get_total_programming_languages()}");
            ResultSet rs = statement.executeQuery();

            if(rs.next()) {
                count = rs.getInt("total_languages");
            }
        } catch(SQLException e){
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }
        return count;
    }

    public static List<ProgrammingLanguage> retrieveProgrammingLanguagesFromDB() {
        List<ProgrammingLanguage> langs = new ArrayList<>();

        try (Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{CALL sp_get_all_programming_languages()}");
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("language_id");
                String languageName = rs.getString("language_name");
                String version = rs.getString("version");
                boolean premium = rs.getBoolean("premium");
                Instant lastUpdated = rs.getTimestamp("last_updated").toInstant();
                String icon = rs.getString("icon");
                String description = rs.getString("description");
                String wikipediaUrl = rs.getString("wikipedia_url");
                String homepageUrl = rs.getString("homepage");
                String githubRepoUrl = rs.getString("github_repo_url");
                boolean availableForCompiler = rs.getBoolean("available_for_compiler");
                int createdYear = rs.getInt("created_year");
                boolean displayedOnHomepage = rs.getBoolean("displayed_on_homepage");
                String wikidataUrl = rs.getString("wikidata_url");
                String stackoverflowUrl = rs.getString("stackoverflow_url");
                String quoraUrl = rs.getString("quora_url");
                String redditUrl = rs.getString("reddit_url");
                String displayName = rs.getString("display_name");

                langs.add(new ProgrammingLanguage(
                        id, HTMLFormatting.escapeXML(languageName), HTMLFormatting.escapeXML(version), premium, lastUpdated, HTMLFormatting.escapeXML(icon),
                        HTMLFormatting.escapeXML(description), HTMLFormatting.escapeXML(wikipediaUrl), HTMLFormatting.escapeXML(homepageUrl), HTMLFormatting.escapeXML(githubRepoUrl),
                        availableForCompiler, createdYear, displayedOnHomepage,
                        HTMLFormatting.escapeXML(wikidataUrl), HTMLFormatting.escapeXML(stackoverflowUrl), HTMLFormatting.escapeXML(quoraUrl), HTMLFormatting.escapeXML(redditUrl), HTMLFormatting.escapeXML(displayName)
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }

        return langs;
    }
}