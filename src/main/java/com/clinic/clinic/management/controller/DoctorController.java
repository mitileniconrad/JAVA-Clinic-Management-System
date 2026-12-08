/**
 *
 * @author mhlul
 */


package com.clinic.clinic.management.controller;

import com.clinic.clinic.management.entity.DoctorSchedule;
import com.clinic.clinic.management.service.DoctorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // Lists all doctors
    @GetMapping
    public String list(Model model) {
        model.addAttribute("doctors",  doctorService.findAll());
        return "doctors";
    }

    // Doctor page with their weekly schedule
    
    @GetMapping("/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        model.addAttribute("doctor",  doctorService.getById(id));
        model.addAttribute("schedules", doctorService.getSchedules(id));
        model.addAttribute("newSchedule", new DoctorSchedule());
        return "doctor-detail";
    }

    // Add a schedule slot (e.g. Monday 08:00 - 16:00)
    
    @PostMapping("/{id}/schedules")
    public String addSchedule(@PathVariable Integer id, @ModelAttribute DoctorSchedule schedule) {
        doctorService.addSchedule(id, schedule);
        return "redirect:/doctors/" + id;
    }
}

