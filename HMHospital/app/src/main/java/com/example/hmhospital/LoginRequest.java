package com.example.hmhospital;

public class LoginRequest {
    private String cnic;
    private String password;

    public LoginRequest(String cnic, String password) {
        this.cnic = cnic;
        this.password = password;
    }
}