package hms_backend.hms_backend.model;

import jakarta.persistence.*;

@Entity
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;

    @Column(unique = true)
    private String cnic;

    @Column(unique = true)
    private String phoneNumber;

    private String password;
    private String bloodGroup;
    private String address;

    public Patient() {
    }

    public Patient(String firstName, String lastName, String cnic, String phoneNumber, String password, String bloodGroup, String address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.cnic = cnic;
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.bloodGroup = bloodGroup;
        this.address = address;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getCnic() { return cnic; }
    public void setCnic(String cnic) { this.cnic = cnic; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

}