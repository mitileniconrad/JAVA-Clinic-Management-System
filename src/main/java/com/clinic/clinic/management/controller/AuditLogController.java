/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.clinic.clinic.management.controller;

import com.clinic.clinic.management.service.AuditService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuditLogController {

    private final AuditService auditService;

    public AuditLogController(AuditService auditService) {
        this.auditService = auditService;
    }

    // Admin only (restrict /audit-log in SecurityConfig)
    @GetMapping("/audit-log")
    public String list(Model model) {
        model.addAttribute("logs", auditService.findAll());
        return "audit-log";
    }
}