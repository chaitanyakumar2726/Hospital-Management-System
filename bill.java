package com.hms.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "bills")
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;

    private double consultationFee;
    private double labCharges;
    private double medicineCharges;

    private double totalAmount;

    private LocalDate billDate;

    public Bill() {}

    public Bill(Long id, Long patientId, double consultationFee, double labCharges,
                double medicineCharges, LocalDate billDate) {

        this.id = id;
        this.patientId = patientId;
        this.consultationFee = consultationFee;
        this.labCharges = labCharges;
        this.medicineCharges = medicineCharges;
        this.billDate = billDate;

        this.totalAmount = consultationFee + labCharges + medicineCharges;
    }

    // Getters & Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
        updateTotal();
    }

    public double getLabCharges() {
        return labCharges;
    }

    public void setLabCharges(double labCharges) {
        this.labCharges = labCharges;
        updateTotal();
    }

    public double getMedicineCharges() {
        return medicineCharges;
    }

    public void setMedicineCharges(double medicineCharges) {
        this.medicineCharges = medicineCharges;
        updateTotal();
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public LocalDate getBillDate() {
        return billDate;
    }

    public void setBillDate(LocalDate billDate) {
        this.billDate = billDate;
    }

    private void updateTotal() {
        this.totalAmount = consultationFee + labCharges + medicineCharges;
    }
}