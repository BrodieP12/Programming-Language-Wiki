package org.example.cardgamewebsite.model;

import org.example.cardgamewebsite.shared.Validators;

import javax.xml.validation.Validator;
import java.time.Instant;

public class User implements Comparable<User> {
    private int userId;
    private String userName;
    private byte[] profileImg;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private char[] password;
    private String language;
    private int status_id;
    private String status;
    private int privileges_id;
    private String privileges;
    private Instant createdAt;
    private String timezone;

    public User() {
    }

    public User(int userId,
                String userName,
                byte[] profileImg,
                String firstName,
                String lastName,
                String email,
                String phone,
                char[] password,
                String language,
                int status_id,
                String status,
                int privileges_id,
                String privileges,
                Instant createdAt,
                String timezone) {
        this.timezone = timezone;
        this.createdAt = createdAt;
        this.privileges_id = privileges_id;
        this.privileges = privileges;
        this.status_id = status_id;
        this.status = status;
        this.language = language;
        this.password = password;
        this.phone = phone;
        this.email = email;
        this.lastName = lastName;
        this.firstName = firstName;
        this.profileImg = profileImg;
        this.userName = userName;
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    public byte[] getProfileImg() {
        return profileImg;
    }
    public void setProfileImg(byte[] profileImg) {
        this.profileImg = profileImg;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if(!Validators.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email address");
        }
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public char[] getPassword() {
        return password;
    }

    public void setPassword(char[] password) {
        if(password != null) {
            String passwordString = String.valueOf(password);
            if(!Validators.isStrongPassword(passwordString)) {
                throw new IllegalArgumentException("Password requires at least 8 characters, and at least 3 of 4: lowercase leter, uppercase letter, number, symbol");
            }
        }
        this.password = password;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
    public int getStatus_id() {
        return status_id;
    }
    public void setStatus_id(int status_id) {
        this.status_id = status_id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getPrivileges_id() {
        return privileges_id;
    }

    public void setPrivileges_id(int privileges_id) {
        this.privileges_id = privileges_id;
    }

    public String getPrivileges() {
        return privileges;
    }

    public void setPrivileges(String privileges) {
        this.privileges = privileges;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    @Override
    public int compareTo(User o) {
        int result = this.lastName.compareTo(o.lastName);
        if (result == 0) {
            result = this.firstName.compareTo(o.firstName);
        }
        return 0;
    }
}