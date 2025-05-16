package org.example.compiletogether.data_access;

import jakarta.servlet.http.HttpServletRequest;
import org.example.compiletogether.model.User;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;
import org.example.shared.Config;
import org.example.shared.HTMLFormatting;
import org.example.shared.NotSus;
import org.example.shared.email.EmailThread;
import org.mindrot.jbcrypt.BCrypt;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.time.Duration;
import java.time.Instant;
import java.util.*;

import static org.example.shared.ImageUtils.detectMimeType;
import static org.example.shared.MySQL_Connect.getConnection;

public class UserDAO {
    public static void main(String[] args) {
        System.out.println(getFavoriteLanguages(1));
    }

    public static List<User> getAll() {
        List<User> list = new ArrayList<>();
        try (Connection connection = getConnection()) {
            CallableStatement cstmt = connection.prepareCall("{call sp_get_all_users()}");
            ResultSet rs = cstmt.executeQuery();
            while (rs.next()) {
                int userId = rs.getInt("user_id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                String email = rs.getString("email");
                String phone = rs.getString("phone");
                char[] password = rs.getString("password").toCharArray();
                String language = rs.getString("language");
                String status = rs.getString("status");
                String privileges = rs.getString("privileges");
                Instant createdAt = rs.getTimestamp("created_at").toInstant();
                String timezone = rs.getString("timezone");
                User user = new User(userId, HTMLFormatting.escapeXML(firstName), HTMLFormatting.escapeXML(lastName), HTMLFormatting.escapeXML(email), phone, password, language, status, privileges, createdAt, timezone);
                list.add(user);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public static boolean usernameExists(String username) {
        int count = 0;
        try(Connection connection = getConnection();
            CallableStatement cstmt = connection.prepareCall("{call sp_does_username_exist(?)}")){
            cstmt.setString(1, username);
            count = cstmt.executeUpdate();
            return count == 1;
        } catch (SQLException e) {
        throw new RuntimeException(e);
        }
    }


    public static User get(String email) {
        User user = null;
        try (Connection connection = getConnection()) {
            CallableStatement cstmt = connection.prepareCall("{call sp_get_user(?)}");
            cstmt.setString(1, email);
            ResultSet rs = cstmt.executeQuery();
            if (rs.next()) {
                int userId = rs.getInt("user_id");
                String firstName = HTMLFormatting.escapeXML(rs.getString("first_name"));
                String lastName = HTMLFormatting.escapeXML(rs.getString("last_name"));
                String phone = rs.getString("phone");
                char[] password = rs.getString("password").toCharArray();
                String language = rs.getString("language");
                String status = rs.getString("status");
                String privileges = rs.getString("privileges");
                Instant createdAt = rs.getTimestamp("created_at").toInstant();
                String timezone = rs.getString("timezone");


                user = new User(userId, firstName, lastName, email, phone, password, language, status, privileges, createdAt, timezone);
                user.setFavoriteLanguages(getFavoriteLanguages(userId));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return user;
    }

    public static boolean addFavoriteProgrammingLanguage(int userID, int langID){
        try (Connection connection = getConnection();
        CallableStatement statement = connection.prepareCall("{CALL sp_add_favorite_programming_language(?,?)}");
        ) {
            statement.setInt(1, userID);
            statement.setInt(2, langID);
            int rowsAdded = statement.executeUpdate();
            return rowsAdded == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean removeFavoriteProgrammingLanguage(int userID, int langID){
        try (Connection connection = getConnection();
             CallableStatement statement = connection.prepareCall("{CALL sp_delete_favorite_programming_language(?,?)}");
        ) {
            statement.setInt(1, userID);
            statement.setInt(2, langID);
            int rowsAdded = statement.executeUpdate();
            return rowsAdded == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Set<ProgrammingLanguage> getFavoriteLanguages(int userID){
        Set<ProgrammingLanguage> langs = new HashSet<>();
        try (Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{call sp_get_favorite_programming_language(?)}");
            statement.setInt(1, userID);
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

    public static boolean add(User user) {
        try (Connection connection = getConnection();
             CallableStatement statement = connection.prepareCall("{CALL sp_add_user(?,?,?,?,?,?,?)}");
        ) {
            statement.setString(1, user.getEmail());
            NotSus aesEncryptor = new NotSus(Config.getEnv("aes_key"));
            NotSus.EncryptedPayload encryptedData = aesEncryptor.encrypt(user.getPassword().toString());
            statement.setString(2, BCrypt.hashpw(String.valueOf(user.getPassword()), BCrypt.gensalt(12)));
            statement.setString(3, user.getStatus());
            statement.setString(4, user.getPrivileges());
            statement.setString(5, "user.getUserName()");
            statement.setString(6, encryptedData.ivBase64);
            statement.setString(7, encryptedData.cipherTextBase64);
            int rowsAdded = statement.executeUpdate();
            return rowsAdded == 1;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean update(String originalEmail, User newUser) {
        User existingUser = get(originalEmail);
        try (Connection connection = getConnection();
             CallableStatement statement = connection.prepareCall("{CALL sp_update_user(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}")
        ) {
            statement.setInt(1, existingUser.getUserId());
            statement.setString(2, existingUser.getFirstName());
            statement.setString(3, existingUser.getLastName());
            statement.setString(4, existingUser.getEmail());
            statement.setString(5, existingUser.getPhone());
            statement.setString(6, existingUser.getLanguage());
            statement.setString(7, existingUser.getStatus());
            statement.setString(8, existingUser.getPrivileges());
            statement.setString(9, existingUser.getTimezone());
            statement.setString(10, newUser.getFirstName());
            statement.setString(11, newUser.getLastName());
            statement.setString(12, newUser.getEmail());
            statement.setString(13, newUser.getPhone());
            statement.setString(14, newUser.getLanguage());
            statement.setString(15, newUser.getStatus());
            statement.setString(16, newUser.getPrivileges());
            statement.setString(17, newUser.getTimezone());
            int rowsAffected = statement.executeUpdate();
            return rowsAffected == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static String passwordReset(String email, HttpServletRequest req) {
        User user = get(email);
        if (user == null) {
            return "No user found that matches that email";
        } else {
            try (Connection connection = getConnection()) {
                String uuid = String.valueOf(UUID.randomUUID());
                CallableStatement statement = connection.prepareCall("{call sp_add_password_reset(?,?)}");
                statement.setString(1, email);
                statement.setString(2, uuid);
                int rowsAffected = statement.executeUpdate();
                if (rowsAffected > 0) {
                    // generate email html
                    String subject = "Reset Password";
                    String message = "<h2>Reset Password</h2>";
                    message += "<p>Please click this link to securely reset your password. This link expires in 30 minutes.</p>";
                    String appURL = "";
                    if (req.isSecure()) {
                        appURL = req.getServletContext().getInitParameter("appURLCloud");
                    } else {
                        appURL = req.getServletContext().getInitParameter("appURLLocal");
                    }
                    String fullURL = String.format("%s/new-password?token=%s", appURL, uuid);
                    message += String.format("<p><a href=\"%s\" target=\"_blank\">%s</a></p>", fullURL, fullURL);
                    message += "<p>If you did not request to reset your password, you can ignore this message and your password will not be changed.</p>";
                    // send email
                    EmailThread emailThread = new EmailThread(email, subject, message);
                    emailThread.start();
                    try {
                        emailThread.join();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    String errorMessage = emailThread.getErrorMessage();
                    if (errorMessage == null || errorMessage.isEmpty()) {
                        return "If there's an account associated with the email entered, we will send a password reset link.";
                    } else {
                        return errorMessage;
                    }
                } else {
                    return "Sorry, we couldn't process your password reset. Try again.";
                }
            } catch (SQLException e) {
                return "SQLException " + e.getMessage();
            }
        }
    }

    public static String getPasswordReset(String token) {
        String email = "";
        try (Connection connection = getConnection();
             CallableStatement statement = connection.prepareCall("{CALL sp_get_password_reset(?)}")) {
            statement.setString(1, token);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Instant now = Instant.now();
                Instant created_at = resultSet.getTimestamp("created_at").toInstant();
                Duration duration = Duration.between(created_at, now);
                long minutesElapsed = duration.toMinutes();
                if (minutesElapsed < 30) {
                    email = resultSet.getString("email");
                }
                int id = resultSet.getInt("id");
                CallableStatement statement2 = connection.prepareCall("{CALL sp_delete_password_reset(?)}");
                statement2.setInt(1, id);
                statement2.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return email;
    }

    public static boolean updatePassword(String email, String password) {
        try (Connection connection = getConnection()) {
            if (connection != null) {
                try (CallableStatement statement = connection.prepareCall("{CALL sp_update_user_password(?, ?)}")) {
                    statement.setString(1, email);
                    String encryptedPassword = BCrypt.hashpw(password, BCrypt.gensalt(12));
                    statement.setString(2, encryptedPassword);
                    int rowsAffected = statement.executeUpdate();
                    return rowsAffected == 1;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public static boolean delete(User user) {
        try (Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{CALL sp_delete_user(?)}");
            statement.setInt(1, user.getUserId());
            int rowsAffected = statement.executeUpdate();
            return rowsAffected == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}