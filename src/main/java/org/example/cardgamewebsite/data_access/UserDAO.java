package org.example.cardgamewebsite.data_access;

import org.example.cardgamewebsite.model.User;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static org.example.cardgamewebsite.shared.AzureSQL_Connect.getConnection;

public class UserDAO {
    public static void main(String[] args) {
        System.out.println(get("delete-me@example.com"));
        //(get("delete-me@example.com").forEach(System.out::println);
    }
    public static List<User> getAll() {
        List<User> list = new ArrayList<>();
        try (Connection connection = getConnection()) {
            try (CallableStatement statement = connection.prepareCall("EXECUTE sp_get_all_users")) {
                try (ResultSet resultSet = statement.executeQuery()) {
                    while (resultSet.next()) {
                        int userId = resultSet.getInt("user_id");
                        byte[] profileImg = resultSet.getBytes("profile_image");
                        String userName = resultSet.getString("username");
                        String firstName = resultSet.getString("first_name");
                        String lastName = resultSet.getString("last_name");
                        String email = resultSet.getString("email");
                        String phone = resultSet.getString("phone");
                        char[] password = resultSet.getString("password").toCharArray();
                        String language = resultSet.getString("language");
                        int status_id = resultSet.getInt("status");
                        String status = resultSet.getString("status_value");
                        int privilege_id = resultSet.getInt("privileges");
                        String privileges = resultSet.getString("privilege_value");
                        Instant createdAt = resultSet.getTimestamp("created_at").toInstant();
                        String timezone = resultSet.getString("timezone");
                        User user = new User(userId, userName, profileImg, firstName, lastName, email, phone, password, language, status_id, status, privilege_id, privileges, createdAt, timezone);
                        list.add(user);
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
    public static User get(String email) {
        User user = null;
        try (Connection connection = getConnection()) {
            if (connection != null) {
                String sql = "EXEC sp_get_user @email = ?";
                try (PreparedStatement statement = connection.prepareStatement(sql)) { // Use PreparedStatement for T-SQL style execution
                    statement.setString(1, email);
                    try (ResultSet resultSet = statement.executeQuery()) {
                        if (resultSet.next()) {
                            int userId = resultSet.getInt("user_id");
                            String userName = resultSet.getString("username");
                            byte[] profileImg = resultSet.getBytes("profile_image");
                            String firstName = resultSet.getString("first_name");
                            String lastName = resultSet.getString("last_name");
                            String phone = resultSet.getString("phone");
                            char[] password = resultSet.getString("password").toCharArray();
                            String language = resultSet.getString("language");
                            int status_id = resultSet.getInt("status_id");
                            String status = resultSet.getString("status_value");
                            int privilege_id = resultSet.getInt("privilege_id");
                            String privileges = resultSet.getString("privilege_value");
                            Instant created_at = resultSet.getTimestamp("created_at").toInstant();
                            String timezone = resultSet.getString("timezone");
                            user = new User(userId, userName, profileImg, firstName, lastName, email, phone, password, language, status_id, status, privilege_id, privileges, created_at, timezone);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return user;
    }
    public static boolean add(User user) {
        String sql = "EXEC sp_add_user @p_profile_image = ?, @p_first_name = ?, @p_last_name = ?, @p_username = ?, @p_email = ?, @p_password = ?";

        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            if (connection != null) {
                statement.setBytes(1, new byte[0]);//user.getProfileImg());
                System.out.println(user.getProfileImg());
                statement.setString(2, "user.getFirstName()");
                System.out.println(user.getFirstName());
                statement.setString(3, "user.getLastName()");
                System.out.println(user.getLastName());
                statement.setString(4, "user.getUserName()");
                System.out.println(user.getUserName());
                statement.setString(5, user.getEmail());
                System.out.println(user.getEmail());
                statement.setString(6, BCrypt.hashpw(String.valueOf(user.getPassword()), BCrypt.gensalt(12)));
                System.out.println(user.getPassword().toString());

                int rowsAdded = statement.executeUpdate();
                return rowsAdded == 1;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error adding user to database", e);
        }

        return false;
    }
}