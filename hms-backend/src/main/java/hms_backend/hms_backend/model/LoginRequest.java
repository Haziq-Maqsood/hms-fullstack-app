package hms_backend.hms_backend.model;

public class LoginRequest {
    private String cnic;
    private String password;

    public String getCnic() { return cnic; }
    public void setCnic(String cnic) { this.cnic = cnic; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}