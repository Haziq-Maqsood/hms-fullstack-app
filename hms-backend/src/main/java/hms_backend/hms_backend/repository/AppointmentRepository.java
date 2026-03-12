package hms_backend.hms_backend.repository;

import hms_backend.hms_backend.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    // Spring Boot automatically translates this into:
    // SELECT COUNT(*) FROM appointment WHERE doctor_id = ? AND appointment_date = ?
    boolean existsByDoctorIdAndAppointmentDate(Long doctorId, LocalDateTime date);
}