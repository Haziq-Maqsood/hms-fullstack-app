package hms_backend.hms_backend.repository;

import hms_backend.hms_backend.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// JpaRepository takes two things: <The Model Name, The Data Type of the Primary Key>
public interface PatientRepository extends JpaRepository<Patient, Long> {
    // Leave this completely empty! Spring Boot automatically gives you methods
    // like .save(), .findAll(), and .findById() behind the scenes.
    // Spring Boot reads this name and automatically turns it into:
    // SELECT * FROM patient WHERE cnic = ? AND password = ?
    Optional<Patient> findByCnicAndPassword(String cnic, String password);
}