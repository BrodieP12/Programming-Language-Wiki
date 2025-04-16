package org.example.compiletogether.data_access;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import io.github.cdimascio.dotenv.Dotenv;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import static org.example.shared.ImageUtils.detectMimeType;
import static org.example.shared.MySQL_Connect.getConnection;

public class ProgrammingLanguageDAO {
    private static Dotenv dotenv = Dotenv.load();
    private static OkHttpClient client = new OkHttpClient();

    public static void main(String[] args) {
        retrieveProgrammingLanguagesFromDB().forEach(System.out::println);
//        try {
//            List<ProgrammingLanguage> languages = retrieveProgrammingLanguagesFromDB();
//
//            if (languages.isEmpty()) {
//                System.out.println("No programming languages found in the database.");
//            } else {
//                for (ProgrammingLanguage lang : languages) {
//                    System.out.println("ID: " + lang.getLanguageId());
//                    System.out.println("Name: " + lang.getLanguageName());
//                    System.out.println("Version: " + lang.getVersion());
//                    System.out.println("Premium: " + lang.isPremium());
//                    System.out.println("Last Updated: " + lang.getLastUpdated());
//                    System.out.println("Icon (data URI starts with): " + (lang.getIconData().length() > 50 ? lang.getIconData().substring(0, 50) + "..." : lang.getIconData()));
//                    System.out.println("Description: " + lang.getDescription());
//                    System.out.println("Wikipedia: " + lang.getWikipediaUrl());
//                    System.out.println("Homepage: " + lang.getHomepageUrl());
//                    System.out.println("GitHub: " + lang.getGithubRepoUrl());
//                    System.out.println("Available for Compiler: " + lang.isAvailableForCompiler());
//                    System.out.println("Created Year: " + lang.getCreatedYear());
//                    System.out.println("Displayed on Homepage: " + lang.isDisplayedOnHomepage());
//                    System.out.println("Wikidata: " + lang.getWikidataUrl());
//                    System.out.println("StackOverflow: " + lang.getStackoverflowUrl());
//                    System.out.println("Quora: " + lang.getQuoraUrl());
//                    System.out.println("Reddit: " + lang.getRedditUrl());
//                    System.out.println("Display Name: " + lang.getDisplayName());
//                    System.out.println("--------------------------------------------------");
//                }
//            }
//        } catch (Exception e) {
//            System.err.println("An error occurred while retrieving data:");
//            e.printStackTrace();
//        }
    }

    public static ProgrammingLanguage[] retrieveAvailableProgrammingLanguagesFromAPI() {
//        String apiURL = dotenv.get("CODE_EXECUTION_API_URL"); // Put in environment variables because there is no security for the api
//        Request request = new Request.Builder()
//                .url(apiURL + "runtimes")
//                .get()
//                .build();
//
//        ProgrammingLanguage[] programmingLanguages = null;
//
//        try {
//            Response response = client.newCall(request).execute();
//            String responseBody = response.body().string();
//            Gson gson = new GsonBuilder()
//                    .setPrettyPrinting()
//                    .create();
//
//            try {
//                programmingLanguages = gson.fromJson(responseBody, ProgrammingLanguage[].class);
//            } catch (JsonSyntaxException | JsonIOException e) {
//                System.out.println(e.getMessage());
//            }
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        return programmingLanguages;
    }

    public static void retrieveLanguagesAddToDB() {
        ProgrammingLanguage[] langs = retrieveAvailableProgrammingLanguagesFromAPI();
        for (ProgrammingLanguage lang : langs) {
            try {
                System.out.println("Adding " + lang.getLanguageName());
                addLanguagesToDB(lang);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static boolean addLanguagesToDB(ProgrammingLanguage language) {
        try (Connection connection = getConnection();
             CallableStatement statement = connection.prepareCall("{CALL sp_add_programming_language(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}")
        ) {
            statement.setString(1, language.getLanguageName());
            statement.setString(2, language.getVersion());
            statement.setBoolean(3, language.isPremium());
            statement.setString(4, language.getDescription());
            statement.setBlob(5, language.getSvgInputStream());
            statement.setString(6, language.getDescription());
            statement.setString(7, language.getWikipediaUrl());
            statement.setString(8, language.getHomepageUrl());
            statement.setString(9, language.getGithubRepoUrl());
            statement.setBoolean(10, language.isAvailableForCompiler());
            statement.setInt(11, language.getCreatedYear());
            statement.setBoolean(12, language.isDisplayedOnHomepage());
            statement.setString(13, language.getWikidataUrl());
            statement.setString(14, language.getStackoverflowUrl());
            statement.setString(15, language.getQuoraUrl());
            statement.setString(16, language.getRedditUrl());
            statement.setString(17, language.getDisplayName());
            int rowsAffected = statement.executeUpdate();
            return rowsAffected == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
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