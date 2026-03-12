package hms_backend.hms_backend.controller;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WebFrontendController {

    // 1. Show Login Page
    @GetMapping("/portal/login")
    public String showLoginPage(HttpSession session) {
        // If they already have a VIP badge, don't show the login screen. Send them straight to the dashboard!
        if (session.getAttribute("adminLoggedIn") != null) {
            return "redirect:/portal/dashboard";
        }
        return "admin-login";
    }

    // 2. Process Login
    @PostMapping("/portal/login")
    public String processLogin(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
        if ("admin".equals(username) && "admin123".equals(password)) {

            // SECURITY UPGRADE: Give them the VIP Badge!
            session.setAttribute("adminLoggedIn", true);
            return "redirect:/portal/dashboard";

        } else {
            model.addAttribute("error", "Incorrect username or password!");
            return "admin-login";
        }
    }

    @Autowired
    private hms_backend.hms_backend.repository.PatientRepository patientRepository;

    @Autowired
    private hms_backend.hms_backend.repository.DoctorRepository doctorRepository;

    @Autowired
    private hms_backend.hms_backend.repository.DepartmentRepository departmentRepository; // ADD THIS!

    @Autowired
    private hms_backend.hms_backend.repository.AppointmentRepository appointmentRepository; // ADD THIS!

    // 3. The Secured Dashboard
    @GetMapping("/portal/dashboard")
    public String showDashboard(HttpSession session, HttpServletResponse response, Model model) {

        // SECURITY UPGRADE: Tell the browser NEVER to cache this page for the "Back" button
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        // SECURITY UPGRADE: Check for the VIP Badge
        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/portal/login"; // No badge? Kick them out!
        }

        model.addAttribute("hospitalName", "HM Hospital Web Portal");
        model.addAttribute("adminName", "System Admin");
        return "dashboard";
    }

    // 4. NEW: The Logout Route
    @GetMapping("/portal/logout")
    public String logout(HttpSession session) {
        // Rip up the VIP Badge and throw it away
        session.invalidate();
        return "redirect:/portal/login";
    }
    // 5. View All Patients
    @GetMapping("/portal/patients")
    public String viewPatients(HttpSession session, HttpServletResponse response, Model model) {

        // Security Check
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/portal/login";
        }

        // Fetch ALL patients from the MySQL database
        java.util.List<hms_backend.hms_backend.model.Patient> allPatients = patientRepository.findAll();

        // Pack the list into the Model so Thymeleaf can read it
        model.addAttribute("patients", allPatients);

        return "patients-list"; // Load the HTML file we are about to create!
    }

    // 6. View Manage Doctors Page
    @GetMapping("/portal/doctors")
    public String manageDoctors(HttpSession session, HttpServletResponse response, Model model) {

        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/portal/login";
        }

        // Send BOTH Doctors and Departments to the HTML page!
        model.addAttribute("doctors", doctorRepository.findAll());
        model.addAttribute("departments", departmentRepository.findAll());
        return "doctors-list";
    }

    // 7. Add a New Doctor
    @PostMapping("/portal/doctors/add")
    public String addDoctor(@RequestParam String firstName,
                            @RequestParam String lastName,
                            @RequestParam String specialization,
                            @RequestParam String pmcNumber, // NEW FIELD
                            @RequestParam double consultationFee,
                            @RequestParam Long departmentId, // NEW FIELD
                            HttpSession session) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/portal/login";
        }

        hms_backend.hms_backend.model.Doctor newDoc = new hms_backend.hms_backend.model.Doctor();
        newDoc.setFirstName(firstName);
        newDoc.setLastName(lastName);
        newDoc.setSpecialization(specialization);
        newDoc.setPmcNumber("PMC-" + pmcNumber); // Adds the "PMC-" prefix just like your JS did!
        newDoc.setConsultationFee(consultationFee);

        // Find the specific department from the database and attach it to the doctor
        hms_backend.hms_backend.model.Department dept = departmentRepository.findById(departmentId).orElse(null);
        newDoc.setDepartment(dept);

        doctorRepository.save(newDoc);
        return "redirect:/portal/doctors";
    }
    // 8. View Manage Appointments Page
    @GetMapping("/portal/appointments")
    public String manageAppointments(HttpSession session, HttpServletResponse response, Model model) {

        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/portal/login";
        }

        // Send all the data the page needs!
        model.addAttribute("appointments", appointmentRepository.findAll());
        model.addAttribute("doctors", doctorRepository.findAll());
        model.addAttribute("patients", patientRepository.findAll());
        return "appointments-list";
    }

    // 9. Create a New Appointment (Admin Side)
    @PostMapping("/portal/appointments/add")
    public String addAppointment(@RequestParam Long patientId,
                                 @RequestParam Long doctorId,
                                 @RequestParam String appointmentDate,
                                 @RequestParam int tokenNumber,
                                 @RequestParam String reason,
                                 HttpSession session) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/portal/login";
        }

        hms_backend.hms_backend.model.Appointment appt = new hms_backend.hms_backend.model.Appointment();

        // Fetch the actual patient and doctor objects from the DB
        hms_backend.hms_backend.model.Patient p = patientRepository.findById(patientId).orElse(null);
        hms_backend.hms_backend.model.Doctor d = doctorRepository.findById(doctorId).orElse(null);

        appt.setPatient(p);
        appt.setDoctor(d);

        // THE FIX: Convert the String from the HTML form into a LocalDateTime object!
        appt.setAppointmentDate(java.time.LocalDateTime.parse(appointmentDate));

        appt.setTokenNumber(tokenNumber);
        appt.setReason(reason);
        appt.setStatus("SCHEDULED"); // Default status

        appointmentRepository.save(appt);

        return "redirect:/portal/appointments";
    }

    // 10. View Manage Departments Page
    @GetMapping("/portal/departments")
    public String manageDepartments(HttpSession session, HttpServletResponse response, Model model) {

        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/portal/login";
        }

        // Fetch all departments
        model.addAttribute("departments", departmentRepository.findAll());
        return "departments-list";
    }

    // 11. Add a New Department
    @PostMapping("/portal/departments/add")
    public String addDepartment(@RequestParam String name,
                                @RequestParam String description,
                                HttpSession session) {

        if (session.getAttribute("adminLoggedIn") == null) {
            return "redirect:/portal/login";
        }

        hms_backend.hms_backend.model.Department dept = new hms_backend.hms_backend.model.Department();
        dept.setName(name);
        dept.setDescription(description);

        departmentRepository.save(dept);

        return "redirect:/portal/departments";
    }
}