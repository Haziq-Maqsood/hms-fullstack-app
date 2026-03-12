package com.example.hmhospital;

public class Appointment {
    private Long id;
    private String appointmentDate;
    private int tokenNumber;
    private String status;
    private Doctor doctor;

    private Patient patient; // 1. ADD THIS LINE!

    public Long getId() { return id; }
    public String getAppointmentDate() { return appointmentDate; }
    public int getTokenNumber() { return tokenNumber; }
    public String getStatus() { return status; }
    public Doctor getDoctor() { return doctor; }

    public Patient getPatient() { return patient; } // 2. ADD THIS LINE!
}