package hms_backend.hms_backend.controller;

import hms_backend.hms_backend.model.Appointment;
import hms_backend.hms_backend.repository.AppointmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin("*")
public class AppointmentController {

    private final AppointmentRepository appointmentRepository;

    public AppointmentController(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> createAppointment(@RequestBody Appointment appointment) {

        // 1. The Safety Check!
        boolean isBooked = appointmentRepository.existsByDoctorIdAndAppointmentDate(
                appointment.getDoctor().getId(),
                appointment.getAppointmentDate()
        );

        // 2. The Verdict
        if (isBooked) {
            // If true, block the save and send back a 400 Bad Request error
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error: The doctor is already booked at this exact date and time.");
        }

        // 3. If false (free), save it and send back a 200 OK success
        Appointment savedAppointment = appointmentRepository.save(appointment);
        return ResponseEntity.ok(savedAppointment);
    }
}