/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.clinic.clinic.management.repository;
import com.clinic.clinic.management.entity.Prescription;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 *
 * @author mhlul
 */





public interface PrescriptionRepository extends JpaRepository<Prescription, Integer> {

    List<Prescription> findByConsultationConsultationId(Integer consultationId);
}
