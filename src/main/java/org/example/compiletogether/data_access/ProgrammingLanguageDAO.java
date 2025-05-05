package org.example.compiletogether.data_access;

import okhttp3.OkHttpClient;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguageAlias;
import org.example.compiletogether.model.ProgrammingLanguageData.BestUsedFor;
import org.example.compiletogether.model.ProgrammingLanguageData.FileExtensions;
import org.example.compiletogether.model.ProgrammingLanguageData.LanguageTypes;
import org.example.compiletogether.model.ProgrammingLanguageData.Paradigms;
import org.example.compiletogether.model.ProgrammingLanguageData.ProCon;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import static org.example.shared.ImageUtils.detectMimeType;
import static org.example.shared.MySQL_Connect.getConnection;

public class ProgrammingLanguageDAO {
    private static OkHttpClient client = new OkHttpClient();

    public static void main(String[] args) {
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

            if(rs.next()) {
                int id = rs.getInt("language_id");
                String languageName = rs.getString("language_name");
                String version = rs.getString("version");
                boolean premium = rs.getBoolean("premium");
                Instant lastUpdated = rs.getTimestamp("last_updated").toInstant();

                // Detect file type and encode as Base64 data URI
                String iconData = "";
                Blob iconBlob = rs.getBlob("icon");
                if (iconBlob != null) {
                    try (InputStream is = iconBlob.getBinaryStream();
                         ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                        byte[] buffer = new byte[1024];
                        int bytesRead;
                        while ((bytesRead = is.read(buffer)) != -1) {
                            baos.write(buffer, 0, bytesRead);
                        }
                        byte[] imageBytes = baos.toByteArray();
                        String mimeType = detectMimeType(imageBytes);
                        String base64 = Base64.getEncoder().encodeToString(imageBytes);
                        iconData = "data:" + mimeType + ";base64," + base64;
                    } catch (Exception e) {
                        throw new RuntimeException("Failed to read and encode icon", e);
                    }
                }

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
                        id, languageName, version, premium, lastUpdated, iconData,
                        description, wikipediaUrl, homepageUrl, githubRepoUrl,
                        availableForCompiler, createdYear, displayedOnHomepage,
                        wikidataUrl, stackoverflowUrl, quoraUrl, redditUrl, displayName
                );
                
                // Now fetch all related data
                // 1. Fetch aliases
                try (CallableStatement aliasStmt = connection.prepareCall("{CALL sp_get_programming_language_aliases(?)}")) {
                    aliasStmt.setInt(1, id);
                    try (ResultSet aliasRs = aliasStmt.executeQuery()) {
                        while (aliasRs.next()) {
                            String alias = aliasRs.getString("alias");
                            programmingLanguage.addAlias(new ProgrammingLanguageAlias(alias));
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
                            programmingLanguage.addBestUsedFor(new BestUsedFor(project, reason));
                        }
                    }
                }

                // 3. Fetch file extensions
                try (CallableStatement feStmt = connection.prepareCall("{CALL sp_get_file_extensions_by_language(?)}")) {
                    feStmt.setInt(1, id);
                    try (ResultSet feRs = feStmt.executeQuery()) {
                        while (feRs.next()) {
                            String fileExt = feRs.getString("file_extension");
                            programmingLanguage.addFileExtensions(new FileExtensions(fileExt));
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
                            programmingLanguage.addLanguageTypes(new LanguageTypes(type, typeDesc));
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
                            programmingLanguage.addParadigms(new Paradigms(paradigm, paradigmDesc));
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
                            programmingLanguage.addProCon(new ProCon(isPro, reason));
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

                // Detect file type and encode as Base64 data URI
                String iconData = "";
                Blob iconBlob = rs.getBlob("icon");
                if (iconBlob != null) {
                    try (InputStream is = iconBlob.getBinaryStream();
                         ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
                        byte[] buffer = new byte[1024];
                        int bytesRead;
                        while ((bytesRead = is.read(buffer)) != -1) {
                            baos.write(buffer, 0, bytesRead);
                        }
                        byte[] imageBytes = baos.toByteArray();
                        String mimeType = detectMimeType(imageBytes); // ← key method
                        String base64 = Base64.getEncoder().encodeToString(imageBytes);
                        iconData = "data:" + mimeType + ";base64," + base64;
                    } catch (Exception e) {
                        throw new RuntimeException("Failed to read and encode icon", e);
                    }
                }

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
                        id, languageName, version, premium, lastUpdated, iconData,
                        description, wikipediaUrl, homepageUrl, githubRepoUrl,
                        availableForCompiler, createdYear, displayedOnHomepage,
                        wikidataUrl, stackoverflowUrl, quoraUrl, redditUrl, displayName
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database query failed: " + e.getMessage(), e);
        }

        return langs;
    }
}