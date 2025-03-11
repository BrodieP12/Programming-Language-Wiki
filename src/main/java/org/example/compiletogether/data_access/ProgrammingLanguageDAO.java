package org.example.compiletogether.data_access;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import io.github.cdimascio.dotenv.Dotenv;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.example.compiletogether.model.ProgrammingLanguage;
import org.example.compiletogether.model.User;

import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import static org.example.shared.MySQL_Connect.getConnection;

public class ProgrammingLanguageDAO {
    private static Dotenv dotenv = Dotenv.load();
    private static OkHttpClient client = new OkHttpClient();

    public static void main(String[] args) {
        retrieveLanguagesAddToDB();
    }


    public static ProgrammingLanguage[] retrieveAvailableProgrammingLanguagesFromAPI() {
        String apiURL = dotenv.get("CODE_EXECUTION_API_URL"); // Put in environment variables because there is no security for the api
        Request request = new Request.Builder()
                .url(apiURL + "runtimes")
                .get()
                .build();

        ProgrammingLanguage[] programmingLanguages = null;

        try {
            Response response = client.newCall(request).execute();
            String responseBody = response.body().string();
            Gson gson = new GsonBuilder()
                    .setPrettyPrinting()
                    .create();

            try {
                programmingLanguages = gson.fromJson(responseBody, ProgrammingLanguage[].class);
            } catch (JsonSyntaxException | JsonIOException e) {
                System.out.println(e.getMessage());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return programmingLanguages;
    }

    public static void retrieveLanguagesAddToDB() {
        ProgrammingLanguage[] langs = retrieveAvailableProgrammingLanguagesFromAPI();
        for (ProgrammingLanguage lang : langs) {
            try {
                System.out.println("Adding " + lang.getLanguage());
                addLanguagesToDB(lang);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        }
    }

    public static boolean addLanguagesToDB(ProgrammingLanguage language) {
        try (Connection connection = getConnection();
             CallableStatement statement = connection.prepareCall("{CALL sp_add_programming_language(?,?)}")
        ) {
            statement.setString(1, language.getLanguage());
            statement.setString(2, language.getVersion());
            int rowsAffected = statement.executeUpdate();
            return rowsAffected == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
//    public static List<ProgrammingLanguage> getAllProgrammingLanguagesFromDB() {
//        return
//    }
}