/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.clinic.clinic.management.service;

import com.clinic.clinic.management.entity.Patient;
import com.clinic.clinic.management.repository.PatientRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
/**
 *
 * @author mhlul
 */




@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final AuditService auditService;
    

   public PatientService(PatientRepository patientRepository, AuditService auditService) {
        this.patientRepository = patientRepository;
        this.auditService = auditService;
        
    }

    // Empty or blank search returns every patient
  public List<Patient> search(String term) {
        if (term == null || term.isBlank()) {
            return patientRepository.findAllByOrderByLastNameAscFirstNameAsc();
        }
        String t = term.trim();
        return patientRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrderByLastNameAsc(t, t);
    }

    // Viewing a patient record is written to the audit log
  public Patient getById(Integer id, String userEmail) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found: " + id));
        auditService.log(userEmail, "VIEW", "Patient", id);
        return patient;
        
    }

    @Transactional
   public Patient save(Patient patient, String userEmail) {
        boolean isNew = patient.getPatientId() == null;
        Patient saved = patientRepository.save(patient);
        auditService.log(userEmail, isNew ? "CREATE" : "UPDATE", "Patient", saved.getPatientId());
        return saved;
    }
}