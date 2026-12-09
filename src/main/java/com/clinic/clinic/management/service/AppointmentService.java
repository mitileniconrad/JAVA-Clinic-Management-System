package com.clinic.clinic.management.service;

import com.clinic.clinic.management.entity.Appointment;
import com.clinic.clinic.management.entity.Doctor;
import com.clinic.clinic.management.entity.Patient;
import com.clinic.clinic.management.entity.User;
import com.clinic.clinic.management.exception.DoubleBookingException;
import com.clinic.clinic.management.repository.AppointmentRepository;
import com.clinic.clinic.management.repository.DoctorRepository;
import com.clinic.clinic.management.repository.DoctorScheduleRepository;
import com.clinic.clinic.management.repository.PatientRepository;
import com.clinic.clinic.management.repository.UserRepository;
import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AppointmentService {

    private static final List<String> STATUSES =
            List.of("Booked", "Checked In", "Completed", "Cancelled", "No-Show");

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final DoctorScheduleRepository scheduleRepository;
    private final UserRepository userRepository;
    private final AuditService auditService;
    

    public AppointmentService
        
        (AppointmentRepository appointmentRepository,
                              PatientRepository patientRepository,
                              DoctorRepository doctorRepository,
                              DoctorScheduleRepository scheduleRepository,
                              UserRepository userRepository,
                              AuditService auditService) 
        {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.scheduleRepository = scheduleRepository;
        this.userRepository = userRepository;
        this.auditService = auditService;
    }

    public List<Appointment> findAll() {
        return appointmentRepository.findAllByOrderByStartTimeDesc();
    }

    
    public Appointment getById(Integer id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found: " + id));
    }
    

    @Transactional
    public Appointment book(Integer patientId, Integer doctorId, LocalDateTime start,
                            int durationMinutes, String reason, String userEmail) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found."));
        Doctor doctor = doctorRepository.findById(doctorId)
                
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found."));
        User bookedBy = userRepository.findByEmail(userEmail)
                
                
                .orElseThrow(() -> new IllegalArgumentException("User not found."));

     LocalDateTime end = start.plusMinutes(durationMinutes);

        // 1. Must be inside the doctor's working hours for that weekday
        String day = start.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        boolean insideSchedule = end.toLocalDate().equals(start.toLocalDate())
                && scheduleRepository.findByDoctorDoctorIdAndDayOfWeek(doctorId, day).stream()
                .anyMatch(s -> !start.toLocalTime().isBefore(s.getStartTime())
                            && !end.toLocalTime().isAfter(s.getEndTime()));
        if (!insideSchedule) {
            throw new IllegalArgumentException("The doctor does not work at that time.");
        }

        // 2. No overlap with another active appointment
        if (appointmentRepository.countOverlapping(doctorId, start, end) > 0) {
            throw new DoubleBookingException("The doctor already has an appointment at that time.");
        }

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setBookedBy(bookedBy);
        appointment.setStartTime(start);
        appointment.setEndTime(end);
        appointment.setStatus("Booked");
        appointment.setReason(reason);

        Appointment saved = appointmentRepository.save(appointment);
        auditService.log(userEmail, "CREATE", "Appointment", saved.getAppointmentId());
        return saved;
    }

    @Transactional
    public void updateStatus(Integer id, String status, String userEmail) {
        if (!STATUSES.contains(status)) {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
        Appointment appointment = getById(id);
        appointment.setStatus(status);
        appointmentRepository.save(appointment);
        auditService.log(userEmail, "UPDATE", "Appointment", id);
    }
    
}
