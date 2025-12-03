package com.hms.model;


import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
public class Prescription {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@ManyToOne
private Appointment appointment;


@Lob
private String notes;


private LocalDateTime createdAt;


public Prescription() {}
public Prescription(Appointment appointment, String notes) {
this.appointment = appointment; this.notes = notes; this.createdAt = LocalDateTime.now();
}


public Long getId() { return id; }
public void setId(Long id) { this.id = id; }
public Appointment getAppointment() { return appointment; }
public void setAppointment(Appointment appointment) { this.appointment = appointment; }
public String getNotes() { return notes; }
public void setNotes(String notes) { this.notes = notes; }
public LocalDateTime getCreatedAt() { return createdAt; }
public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}