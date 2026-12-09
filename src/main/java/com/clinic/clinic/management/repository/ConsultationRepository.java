/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.clinic.clinic.management.repository;

import com.clinic.clinic.management.entity.Consultation;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 *
 * @author mhlul
 */




public interface ConsultationRepository extends JpaRepository<Consultation, Integer> {

    List<Consultation> findByAppointmentPatientPatientIdOrderByConsultationDateDesc(Integer patientId);
}