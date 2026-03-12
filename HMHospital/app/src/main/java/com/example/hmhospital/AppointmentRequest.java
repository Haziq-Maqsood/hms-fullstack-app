package com.example.hmhospital;

public class AppointmentRequest {
    private PatientObject patient;
    private DoctorObject doctor;
    private String appointmentDate;
    private int tokenNumber;
    private String reason;
    private String status;

    public AppointmentRequest(Long patientId, Long doctorId, String appointmentDate, String reason) {
        this.patient = new PatientObject(patientId);
        this.doctor = new DoctorObject(doctorId);
        this.appointmentDate = appointmentDate;
        // Generating a random token between 1 and 100 for now!
        this.tokenNumber = (int) (Math.random() * 100) + 1;
        this.reason = reason;
        this.status = "SCHEDULED";
    }

    // These inner classes perfectly mimic the JSON structure Spring Boot wants!
    private static class PatientObject {
        Long id;
        PatientObject(Long id) { this.id = id; }
    }

    private static class DoctorObject {
        Long id;
        DoctorObject(Long id) { this.id = id; }
    }
}