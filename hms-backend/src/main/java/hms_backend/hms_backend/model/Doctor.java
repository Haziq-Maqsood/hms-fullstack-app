package hms_backend.hms_backend.model;

import jakarta.persistence.*;

@Entity
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String specialization;
    private String pmcNumber;
    private Double consultationFee;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    public Doctor() {
    }

    public Doctor(String firstName, String lastName, String specialization, String pmcNumber, Double consultationFee, Department department) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialization = specialization;
        this.pmcNumber = pmcNumber;
        this.consultationFee = consultationFee;
        this.department = department;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getPmcNumber() { return pmcNumber; }
    public void setPmcNumber(String pmcNumber) { this.pmcNumber = pmcNumber; }

    public Double getConsultationFee() { return consultationFee; }
    public void setConsultationFee(Double consultationFee) { this.consultationFee = consultationFee; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}