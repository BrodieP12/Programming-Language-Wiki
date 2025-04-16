package org.example.compiletogether.data_access;

import org.example.compiletogether.model.Address;
import org.example.compiletogether.model.ProgrammingLanguageData.Designer;
import org.example.compiletogether.model.ProgrammingLanguageData.Developer;
import org.example.compiletogether.model.ProgrammingLanguageData.LanguageTypes;
import org.example.compiletogether.model.Vendor;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.example.shared.MySQL_Connect.getConnection;

public class LookupDAO {
    public static List<Designer> getAllDesigners() {
        List<Designer> designers = new ArrayList<>();
        try(Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{CALL sp_get_all_designers()}");
            ResultSet rs = statement.executeQuery();
            while(rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                designers.add(new Designer(id, name));
            }
        } catch(SQLException e) {
            throw new RuntimeException("Query error - " +  e.getMessage());
        }
        return designers;
    }
    public static List<Developer> getAllDevelopers() {
        List<Developer> developers = new ArrayList<>();
        try(Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{CALL sp_get_all_developers()}");
            ResultSet rs = statement.executeQuery();
            while(rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                developers.add(new Developer(id, name));
            }
        } catch(SQLException e) {
            throw new RuntimeException("Query error - " +  e.getMessage());
        }
        return developers;
    }
    public static List<LanguageTypes> getAllLanguageTypes() {
        List<LanguageTypes> langtype = new ArrayList<>();
        try(Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{CALL sp_get_all_language_types()}");
            ResultSet rs = statement.executeQuery();
            while(rs.next()) {
                int id = rs.getInt("id");
                String type = rs.getString("type");
                String description = rs.getString("description");
                langtype.add(new LanguageTypes(id, type, description));
            }
        } catch(SQLException e) {
            throw new RuntimeException("Query error - " +  e.getMessage());
        }
        return langtype;
    }
}
