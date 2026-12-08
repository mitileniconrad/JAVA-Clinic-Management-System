/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.clinic.clinic.management.controller;

/**
 *
 * @author mhlul
 */


import com.clinic.clinic.management.entity.Consultation;
import com.clinic.clinic.management.entity.Prescription;
import com.clinic.clinic.management.service.AppointmentService;
import com.clinic.clinic.management.service.ConsultationService;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/consultations")
public class ConsultationController {

    private final ConsultationService consultationService;
    private final AppointmentService appointmentService;

    public ConsultationController(ConsultationService consultationService,
                                  AppointmentService appointmentService) {
        this.consultationService = consultationService;
        this.appointmentService = appointmentService;
    }

    // Consultation form for one appointment
    
    @GetMapping("/new")
    public String newForm(@RequestParam Integer appointmentId, Model model) {
        model.addAttribute("appointment", appointmentService.getById(appointmentId));
        model.addAttribute("consultation", new Consultation());
        return "consultation-form";
        
    }
    
     // Save consultation
    @PostMapping("/save")
    
    public String save(@RequestParam Integer appointmentId,
                       @ModelAttribute Consultation consultation,
                       Principal principal) {
        
        Consultation saved = consultationService.create(appointmentId, consultation, principal.getName());
        return "redirect:/consultations/" +  saved.getConsultationId();
    }

    // Consultation details and its prescriptions
    
    @GetMapping("/{id}")
    public String detail(@PathVariable Integer id, Model model, Principal principal) {
        
        model.addAttribute("consultation" , consultationService.getById(id, principal.getName()));
        model.addAttribute("prescriptions", consultationService.getPrescriptions(id));
        model.addAttribute("newPrescription", new Prescription());  
        return "consultation-detail";
        
              
    }
        @PostMapping("/{id}/prescriptions")
    public String addPrescription(@PathVariable Integer id,
                                  @ModelAttribute Prescription prescription,
                                  Principal principal) {
        consultationService.addPrescription(id, prescription, principal.getName());
        return "redirect:/consultations/" + id;
    }
    

}


