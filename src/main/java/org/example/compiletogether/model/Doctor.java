package org.example.compiletogether.model;

import org.example.compiletogether.data_access.DoctorDAO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Doctor {
    private int id;
    private String firstName;
    private String lastName;
    private String[] specialties;
    private String[] specialtyIds;

    public Doctor() {
    }

    public Doctor(int id, String firstName, String lastName, String[] specialties) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialties = specialties;
    }
    public Doctor(int id, String firstName, String lastName, String[] specialties, String[] specialtyIds) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialties = specialties;
        this.specialtyIds = specialtyIds;
    }

    public int getID() {
        return id;
    }

    public void setID(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if(firstName == null || firstName.strip().length() == 0) {
            throw new IllegalArgumentException("First Name is required");
        }
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if(lastName == null || lastName.strip().length() == 0) {
            throw new IllegalArgumentException("Last Name is required");
        }
        this.lastName = lastName;
    }

    public String[] getSpecialties() {
        return specialties;
    }

    public void setSpecialties(String[] specialties) {
        this.specialties = specialties;
    }

    public String[] getSpecialtyIds() {
        for (int i = 0; i < specialtyIds.length; i++) {
            // Check for null elements to avoid NullPointerException
            if (specialtyIds[i] != null) {
                // Use stripTrailing() and assign the result back to the array element
                specialtyIds[i] = specialtyIds[i].trim();
            }
        }
        return specialtyIds;
    }
    public void setSpecialtyIds(String[] specialtyIds) {
        this.specialtyIds = specialtyIds;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", specialties=" + Arrays.toString(specialties) +
                '}';
    }
}
