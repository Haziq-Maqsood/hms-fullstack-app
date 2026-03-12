package com.example.hmhospital;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

    // The Registration Route
    @POST("patients")
    Call<Patient> registerPatient(@Body Patient patient);

    // The NEW Login Route!
    @POST("patients/login")
    Call<Patient> loginPatient(@Body LoginRequest loginRequest);

    // THE NEW ROUTE: Get all doctors
    @GET("doctors")
    Call<java.util.List<Doctor>> getAllDoctors();
    // THE NEW ROUTE: Book an appointment
    @POST("appointments")
    Call<Void> bookAppointment(@Body AppointmentRequest request);

    // THE NEW ROUTE: Get Appointments
    @GET("appointments")
    Call<java.util.List<Appointment>> getAllAppointments();

    @GET("departments") // We'll just try to fetch departments as a test
    Call<java.util.List<Object>> checkConnection();
}