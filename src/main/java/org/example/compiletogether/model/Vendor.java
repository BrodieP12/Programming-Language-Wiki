package org.example.compiletogether.model;

public class Vendor {
    private String vendor_id;
    private String vendor_name;
    private Address address;

    public Vendor() {
    }

    public Vendor(String vendor_id, String vendor_name, Address address) {
        setVend_id(vendor_id);
        setVend_name(vendor_name);
        setAddress(address);
    }

    public String getVend_id() {
        return vendor_id;
    }

    public void setVend_id(String vendor_id) {
        if(vendor_id == null || vendor_id.strip().length() == 0) {
            throw new IllegalArgumentException("Vendor ID is required");
        }
        this.vendor_id = vendor_id;
    }

    public String getVend_name() {
        return vendor_name;
    }

    public void setVend_name(String vendor_name) {
        if(vendor_name == null || vendor_name.strip().length() == 0) {
            throw new IllegalArgumentException("Vendor Name is required");
        }
        this.vendor_name = vendor_name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        if(address == null) {
            throw new IllegalArgumentException("Address is required");
        }
        this.address = address;
    }

    @Override
    public String toString() {
        return "Vendor{" +
                "vendor_id='" + vendor_id + '\'' +
                ", vendor_name='" + vendor_name + '\'' +
                ", address=" + address +
                '}';
    }
}
