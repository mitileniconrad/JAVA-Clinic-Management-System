/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.clinic.clinic.management.entity;
import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.*;

/**
 *
 * @author mhlul
 */


@Entity
@Table(name = "Patients")
public class Patient {

  @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "patient_id")
    private Integer patientId;

    @Column(name = "first_name")
   private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "date_of_birth")
   private LocalDate dateOfBirth;

    @Column(name = "gender")
    private String gender;

    @Column(name = "phone")
   private String phone;

    @Column(name = "email")
    private String email;

    @Column(name = "address")
   private String address;

    @Column(name = "medical_aid_scheme")
    private String medicalAidScheme;

    @Column(name = "medical_aid_number")
   private String medicalAidNumber;

   @Column(name = "emergency_number")
    private String emergencyNumber;

   @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public Integer getPatientId() {
      return patientId;
    }

    public void setPatientId(Integer patientId) {
      this.patientId = patientId;
      
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
      return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfBirth() {
      return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
      this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

   public void setGender(String gender) {
     this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMedicalAidScheme() {
        return medicalAidScheme;
    }

    public void setMedicalAidScheme(String medicalAidScheme) {
        this.medicalAidScheme = medicalAidScheme;
    }

    public String getMedicalAidNumber() {
        return medicalAidNumber;
    }

    public void setMedicalAidNumber(String medicalAidNumber) {
       this.medicalAidNumber = medicalAidNumber;
    }

   public String getEmergencyNumber() {
        return emergencyNumber;
    }

   public void setEmergencyNumber(String emergencyNumber) {
        this.emergencyNumber = emergencyNumber;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

   public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
