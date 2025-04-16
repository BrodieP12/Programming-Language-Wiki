package org.example.compiletogether.data_access;

import org.example.compiletogether.model.ProgrammingLanguageData.SuggestedLanguage;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import static org.example.shared.MySQL_Connect.getConnection;

public class SuggestedLanguageDAO {
    public static boolean InsertSuggestion(SuggestedLanguage suggestedLanguage) {
        try (Connection connection = getConnection();
             CallableStatement statement = connection.prepareCall("{CALL sp_insert_suggested_language(?,?,?)}")
        ) {
            statement.setString(1, suggestedLanguage.getName());
            statement.setInt(2, suggestedLanguage.getSubmittedBy().getUserId());
            statement.setBoolean(3, suggestedLanguage.isApproved());
            int rowsAffected = statement.executeUpdate();
            return rowsAffected == 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
