package com.example.hmhospital;

public class Patient {
    private String firstName;
    private Long id; // ADD THIS!
    private String lastName;
    private String cnic;
    private String phoneNumber;
    private String password;
    private String bloodGroup;
    private String address;

    public String getFirstName() {
        return firstName;
    }
    public Long getId() { return id; }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Constructor
    public Patient(String firstName, String lastName, String cnic, String phoneNumber, String password, String bloodGroup, String address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.cnic = cnic;
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.bloodGroup = bloodGroup;
        this.address = address;
    }

    // You can generate Getters/Setters here later if needed, but Retrofit only needs the constructor and fields for now!
}