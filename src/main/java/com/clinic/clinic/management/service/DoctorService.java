/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.clinic.clinic.management.service;

import com.clinic.clinic.management.entity.Doctor;
import com.clinic.clinic.management.entity.DoctorSchedule;
import com.clinic.clinic.management.repository.DoctorRepository;
import com.clinic.clinic.management.repository.DoctorScheduleRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 *
 * @author mhlul
 */

@Service

public class DoctorService {

    // Repository for performing CRUD and lookup operations on Doctor entities
    
    private final DoctorRepository doctorRepository;

    // Repository for managing doctor availability and schedules
    private final DoctorScheduleRepository scheduleRepository;

  
      ///Constructor for  a new DoctorService with the required repositories.

    public DoctorService(DoctorRepository doctorRepository,
                         DoctorScheduleRepository scheduleRepository) {
        this.doctorRepository = doctorRepository;
        this.scheduleRepository = scheduleRepository;
    }

    /**
     * Retrieves all doctors from the repository.
     *
     * @returns a list of all {@link Doctor} entities
     */
    
    
    public List<Doctor> findAll() {
     return doctorRepository.findAll();
     
    }


    public Doctor getById(Integer id) {
    return doctorRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Doctor not found: " + id)); //appropriate message if the doctor id is not found
    }

    public List<DoctorSchedule> getSchedules(Integer doctorId) {
     return scheduleRepository.findByDoctorDoctorId(doctorId);
    }

    @Transactional
    public DoctorSchedule addSchedule(Integer doctorId, DoctorSchedule schedule) {
        if (schedule.getStartTime() == null || schedule.getEndTime() == null
                
                || !schedule.getStartTime().isBefore(schedule.getEndTime())) {
            
      throw new IllegalArgumentException("Start time must be before end time.");//throw a message if the user does not make the start time before end time
        }
        
        
        schedule.setDoctor(getById(doctorId));
        return scheduleRepository.save(schedule);
    }
}