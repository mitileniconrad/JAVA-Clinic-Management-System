package com.clinic.clinic.management.service;

import com.clinic.clinic.management.entity.Appointment;
import com.clinic.clinic.management.entity.Consultation;
import com.clinic.clinic.management.entity.Prescription;
import com.clinic.clinic.management.repository.AppointmentRepository;
import com.clinic.clinic.management.repository.ConsultationRepository;
import com.clinic.clinic.management.repository.PrescriptionRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final PrescriptionRepository prescriptionRepository;
    private final AppointmentRepository appointmentRepository;
    private final AuditService auditService;

    public ConsultationService(ConsultationRepository consultationRepository,
                               PrescriptionRepository prescriptionRepository,
                               AppointmentRepository appointmentRepository,
                               AuditService auditService) {
        this.consultationRepository = consultationRepository;
        this.prescriptionRepository = prescriptionRepository;
        this.appointmentRepository = appointmentRepository;
        this.auditService = auditService;
    }

    @Transactional
    public Consultation create(Integer appointmentId, Consultation consultation, String userEmail) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found: " + appointmentId));
        consultation.setAppointment(appointment);
        consultation.setDoctor(appointment.getDoctor());
        Consultation saved = consultationRepository.save(consultation);
        auditService.log(userEmail, "CREATE", "Consultation", saved.getConsultationId());
        return saved;
    }

    // Viewing a consultation is written to the audit log
    public Consultation getById(Integer id, String userEmail) {
        Consultation consultation = consultationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Consultation not found: " + id));
        auditService.log(userEmail, "VIEW", "Consultation", id);
        return consultation;
    }

    public List<Prescription> getPrescriptions(Integer consultationId) {
        return prescriptionRepository.findByConsultationConsultationId(consultationId);
    }

    public List<Consultation> getHistoryForPatient(Integer patientId) {
        return consultationRepository.findByAppointmentPatientPatientIdOrderByConsultationDateDesc(patientId);
    }

    @Transactional
    public Prescription addPrescription(Integer consultationId, Prescription prescription, String userEmail) {
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new IllegalArgumentException("Consultation not found: " + consultationId));
        prescription.setConsultation(consultation);
        Prescription saved = prescriptionRepository.save(prescription);
        auditService.log(userEmail, "CREATE", "Prescription", saved.getPrescriptionId());
        return saved;
    }
}