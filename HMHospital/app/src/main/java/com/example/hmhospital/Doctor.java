package com.example.hmhospital;

public class Doctor {
    private Long id;
    private String firstName;
    private String lastName;
    private String specialization;
    private double consultationFee;

    // Getters so we can read the data
    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getSpecialization() { return specialization; }
    public double getConsultationFee() { return consultationFee; }
}