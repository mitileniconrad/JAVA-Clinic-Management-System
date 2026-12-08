package com.clinic.clinic.management.controller;

import com.clinic.clinic.management.entity.Patient;
import com.clinic.clinic.management.service.ConsultationService;
import com.clinic.clinic.management.service.PatientService;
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
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;
    private final ConsultationService consultationService;

    public PatientController(PatientService patientService, ConsultationService consultationService) {
        this.patientService = patientService;
        this.consultationService = consultationService;
    }
    

    // List and search patients
    @GetMapping
    public String list
        (@RequestParam(required = false) String search, Model model) 
                
        model.addAttribute("patients", patientService.search(search));
        model.addAttribute("search", search);
        return "patients";
    }

    
    // Empty registration form
        
    @GetMapping("/new")
    
    public String newForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "patient-form";
    }

    // Save new patient
    @PostMapping("/save")
    public String save(@ModelAttribute Patient patient, Principal principal) {
        patientService.save(patient, principal.getName());
        return "redirect:/patients";
        
    }

    // Patient details and consultation history (logs a VIEW in the audit log)
    
    @GetMapping("/{id}")
    public String detail(@PathVariable Integer id, Model model, Principal principal) {
        model.addAttribute ("patient", patientService.getById(id, principal.getName()));
        model.addAttribute("history", consultationService.getHistoryForPatient(id));
        return "patient-detail";
    }
}
