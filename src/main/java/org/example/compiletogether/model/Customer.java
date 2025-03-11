package org.example.compiletogether.model;

public class Customer {
    private String customer_id;
    private String customer_name;
    private String customer_address;
    private String customer_city;
    private String customer_state;
    private String customer_zip;
    private String customer_country;
    private String customer_contact;
    private String customer_email;

    public Customer(String customer_id, String customer_name, String customer_address, String customer_city, String customer_state, String customer_zip, String customer_country, String customer_contact, String customer_email) {
        this.customer_id = customer_id;
        this.customer_name = customer_name;
        this.customer_address = customer_address;
        this.customer_city = customer_city;
        this.customer_state = customer_state;
        this.customer_zip = customer_zip;
        this.customer_country = customer_country;
        this.customer_contact = customer_contact;
        this.customer_email = customer_email;
    }

    public String getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(String customer_id) {
        this.customer_id = customer_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getCustomer_address() {
        return customer_address;
    }

    public void setCustomer_address(String customer_address) {
        this.customer_address = customer_address;
    }

    public String getCustomer_city() {
        return customer_city;
    }

    public void setCustomer_city(String customer_city) {
        this.customer_city = customer_city;
    }

    public String getCustomer_state() {
        return customer_state;
    }

    public void setCustomer_state(String customer_state) {
        this.customer_state = customer_state;
    }

    public String getCustomer_zip() {
        return customer_zip;
    }

    public void setCustomer_zip(String customer_zip) {
        this.customer_zip = customer_zip;
    }

    public String getCustomer_country() {
        return customer_country;
    }

    public void setCustomer_country(String customer_country) {
        this.customer_country = customer_country;
    }

    public String getCustomer_contact() {
        return customer_contact;
    }

    public void setCustomer_contact(String customer_contact) {
        this.customer_contact = customer_contact;
    }

    public String getCustomer_email() {
        return customer_email;
    }

    public void setCustomer_email(String customer_email) {
        this.customer_email = customer_email;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customer_id='" + customer_id + '\'' +
                ", customer_name='" + customer_name + '\'' +
                ", customer_address='" + customer_address + '\'' +
                ", customer_city='" + customer_city + '\'' +
                ", customer_state='" + customer_state + '\'' +
                ", customer_zip='" + customer_zip + '\'' +
                ", customer_country='" + customer_country + '\'' +
                ", customer_contact='" + customer_contact + '\'' +
                ", customer_email='" + customer_email + '\'' +
                '}';
    }
}
