package org.example.compiletogether.data_access;

import okhttp3.Call;
import org.example.compiletogether.model.Customer;
import org.example.compiletogether.model.Doctor;
import org.example.compiletogether.model.Specialty;
import org.example.compiletogether.model.Vendor;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.example.shared.MySQL_Connect.getConnection;

public class DoctorDAO {
    public static List<Doctor> getDoctorsAdmin() {
        List<Doctor> doctors = new ArrayList<>();
        try (Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{CALL sp_get_doctors_with_specialties()}");
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                int doctor_id = rs.getInt("doctor_id");
                String first_name = rs.getString("first_name");
                String last_name = rs.getString("last_name");
                String specialties = rs.getString("specialties");
                doctors.add(new Doctor(doctor_id, first_name, last_name, specialties.split(",")));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Query error - " + e.getMessage());
        }
        return doctors;
    }

    public static List<Specialty> getSpecialties() {
        List<Specialty> specialties = new ArrayList<>();
        try (Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{CALL sp_get_specialties()}");
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                int specialty_id = rs.getInt("id");
                String specialty_name = rs.getString("name");
                specialties.add(new Specialty(specialty_id, specialty_name));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Query error - " + e.getMessage());
        }
        return specialties;
    }

    public static boolean countDoctorsWithFirstLastName(String firstName, String lastName) {
        int count = 0;
        try(Connection connection = getConnection()){
            CallableStatement statement = connection.prepareCall("{CALL sp_count_doctors_with_first_last_name(?,?)}");
            statement.setString(1, firstName);
            statement.setString(2, lastName);
            ResultSet rs = statement.executeQuery();
            if(rs.next()){
                count = rs.getInt("total_doctors_with_name");
            }
        } catch (SQLException e){
            throw new RuntimeException("Query error - " + e.getMessage());
        }
        return count == 1;
    }

    public static boolean addDoctorWithSpecialties(Doctor doctor, String specialtyIDs) {
        try(Connection connection = getConnection()) {
            CallableStatement statement = connection.prepareCall("{CALL sp_add_doctor_with_specialties(?, ?, ?)}");
            statement.setString(1, doctor.getFirstName());
            statement.setString(2, doctor.getLastName());
            statement.setString(3, specialtyIDs);
            int rowsAffected = statement.executeUpdate();
            return rowsAffected == 1;
        } catch(SQLException e) {
            return false;
        }
    }

    public static Doctor getDoctorByID(int id) {
        Doctor doctor = null;
        try(Connection connection = getConnection()){
            CallableStatement statement = connection.prepareCall("{CALL sp_get_doctor_by_id(?)}");
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();
            if(rs.next()){
                doctor = new Doctor(
                        rs.getInt("doctor_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("specialties").split(","),
                        rs.getString("specialty_ids").split(",")
                );
            }
        } catch(SQLException e){
            throw new RuntimeException("Query error - " + e.getMessage());
        }
        return doctor;
    }

    public static boolean updateDoctor(int ID, Doctor oldDoctor, Doctor newDoctor, String specialtyIDs) {
        int rowsAffected = 0;
        try(Connection connection = getConnection()){
            CallableStatement statement = connection.prepareCall("{CALL sp_update_doctor_with_specialties(?,?,?,?,?,?)}");
            statement.setInt(1, ID);
            statement.setString(2, oldDoctor.getFirstName());
            statement.setString(3, oldDoctor.getLastName());
            statement.setString(4, newDoctor.getFirstName());
            statement.setString(5, newDoctor.getLastName());
            statement.setString(6, specialtyIDs);
            rowsAffected = statement.executeUpdate();
            return rowsAffected == 1;
        } catch (SQLException e){
            throw new RuntimeException("Query error - " + e.getMessage());
        }
    }
}