package com.hms.model;


import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
public class Appointment {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@ManyToOne
private Patient patient;


@ManyToOne
private Doctor doctor;


private LocalDateTime appointmentAt;
private String status; // SCHEDULED, COMPLETED, CANCELLED


public Appointment() {}


public Appointment(Patient patient, Doctor doctor, LocalDateTime appointmentAt, String status) {
this.patient = patient; this.doctor = doctor; this.appointmentAt = appointmentAt; this.status = status;
}


public Long getId() { return id; }
public void setId(Long id) { this.id = id; }
public Patient getPatient() { return patient; }
public void setPatient(Patient patient) { this.patient = patient; }
public Doctor getDoctor() { return doctor; }
public void setDoctor(Doctor doctor) { this.doctor = doctor; }
public LocalDateTime getAppointmentAt() { return appointmentAt; }
public void setAppointmentAt(LocalDateTime appointmentAt) { this.appointmentAt = appointmentAt; }
public String getStatus() { return status; }
public void setStatus(String status) { this.status = status; }
}