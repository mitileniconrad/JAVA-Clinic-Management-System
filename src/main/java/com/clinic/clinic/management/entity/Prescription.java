/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.clinic.clinic.management.entity;
import jakarta.persistence.*;
/**
 *
 * @author mhlul
 */

@Entity
@Table(name = "Prescriptions")
public class Prescription {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(name = "prescription_id")
   
    private Integer prescriptionId;

  @ManyToOne
   @JoinColumn(name = "consultation_id")
    private Consultation consultation;

    @Column(name = "medication")
     private String medication;

    @Column(name = "dosage")
   private String dosage;

   @Column(name = "diagnosis")
    private String diagnosis;

    @Column(name = "frequency")
    private String frequency;

    @Column(name = "duration_days")
    private Integer durationDays;

    public Integer getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(Integer prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public Consultation getConsultation() {
        return consultation;
    }

   public void setConsultation(Consultation consultation) {
    this.consultation = consultation;
    }

    public String getMedication() {
    return medication;
    }

   public void setMedication(String medication) {
    this.medication = medication;
    }

   public String getDosage() {
    return dosage;
    }

    public void setDosage(String dosage) {
     this.dosage = dosage;
    }

   public String getDiagnosis() {
        return diagnosis;
    }

    
    public void setDiagnosis(String diagnosis) {
    this.diagnosis = diagnosis;
    }

    public String getFrequency() {
    return frequency;
    
    }

    public void setFrequency(String frequency) {
     this.frequency = frequency;
    }

    public Integer getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(Integer durationDays) {
        this.durationDays = durationDays;
    }
}

