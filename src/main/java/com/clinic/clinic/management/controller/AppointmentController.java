/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.clinic.clinic.management.controller;

/**
 *
 * @author mhlul
 */

import com.clinic.clinic.management.exception.DoubleBookingException;
import com.clinic.clinic.management.service.AppointmentService;
import com.clinic.clinic.management.service.DoctorService;
import com.clinic.clinic.management.service.PatientService;
import java.security.Principal;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/appointments")

public class AppointmentController {

    private final AppointmentService appointmentService;
    private final PatientService patientService;
    private final DoctorService doctorService;

    public AppointmentController(AppointmentService appointmentService,
                                 PatientService patientService,
                                 DoctorService doctorService) {
        this.appointmentService = appointmentService;
        this.patientService = patientService;
        this.doctorService = doctorService;
    }

    
    // List all appointments
    @GetMapping
    public String list(Model model) {
        model.addAttribute("appointments", appointmentService.findAll());
        return "appointments";
    }
    
    
    // Booking form (needs patient and doctor dropdowns)
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("patients", patientService.search(null));
        model.addAttribute("doctors", doctorService.findAll());
        return "appointment-form";
    }

    // Book an appointment - the service checks schedule hours and double-booking
    @PostMapping("/book")
    public String book(@RequestParam Integer patientId,
                       @RequestParam Integer doctorId,
                       @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
                       @RequestParam(defaultValue = "30") int durationMinutes,
                       @RequestParam(required = false) String reason,
                       Principal principal,
                       RedirectAttributes redirect) {
        try {
            
            appointmentService.book(patientId, doctorId, startTime, durationMinutes, reason, principal.getName());
            redirect.addFlashAttribute("success", "Appointment booked.");
            return "redirect:/appointments";
        } 
        catch (DoubleBookingException | IllegalArgumentException e) 
            
        {
            redirect.addFlashAttribute("error", e.getMessage());
            return "redirect:/appointments/new";
        }
    }

    // Change status: Booked, Checked In, Completed, Cancelled, No-Show
    @PostMapping("/{id}/status")
    public String updateStatus( @PathVariable Integer id,
                               @RequestParam String status,
                               Principal principal) {
        appointmentService.updateStatus(id, status, principal.getName());
        return "redirect:/appointments";
    }
}
