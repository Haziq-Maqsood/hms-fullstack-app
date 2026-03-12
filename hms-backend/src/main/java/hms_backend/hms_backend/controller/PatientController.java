package hms_backend.hms_backend.controller;

import hms_backend.hms_backend.model.LoginRequest;
import hms_backend.hms_backend.model.Patient;
import hms_backend.hms_backend.repository.PatientRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController // Tells Spring this class handles web requests
@RequestMapping("/api/patients") // The base URL for all methods in this class
@CrossOrigin("*")
public class PatientController {

    private final PatientRepository patientRepository;

    // This constructor injects our repository so we can use database commands
    public PatientController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // 1. GET Request: Fetches all patients from the database
    @GetMapping
    public List<Patient> getAllPatients() {
        return patientRepository.findAll(); // Automatically runs SELECT * FROM patient
    }

    // 2. POST Request: Saves a new patient to the database
    @PostMapping
    public Patient createPatient(@RequestBody Patient patient) {
        return patientRepository.save(patient); // Automatically runs INSERT INTO patient
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginPatient(@RequestBody LoginRequest loginRequest) {

        // Go search the database for a matching CNIC and Password
        Optional<Patient> patient = patientRepository.findByCnicAndPassword(loginRequest.getCnic(), loginRequest.getPassword());

        // If the patient exists (CNIC and Pass match)
        if (patient.isPresent()) {
            return ResponseEntity.ok(patient.get()); // Send the full patient profile back to Android!
        } else {
            // If they typed the wrong password or CNIC
            return ResponseEntity.status(401).body("Invalid CNIC or Password");
        }
    }
}