/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.clinic.clinic.management.repository;

import com.clinic.clinic.management.entity.Appointment;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
/**
 *
 * @author mhlul
 */



public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

    List<Appointment> findAllByOrderByStartTimeDesc();

    // Counts all active appointments for the doctor that overlap the requested time range
    @Query("""
            select count(a) from Appointment a
            where a.doctor.doctorId = :doctorId
              and a.status not in ('Cancelled', 'No-Show')
              and a.startTime < :end
              and a.endTime > :start
            """)
  long countOverlapping(@Param("doctorId") Integer doctorId,
                          @Param("start") LocalDateTime start,
                          @Param("end") LocalDateTime end);
}