package com.example.vitalsignsdashboard.controller;

import com.example.vitalsignsdashboard.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private PatientService patientService;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("patients", patientService.getAllPatients());
        return "dashboard";
    }
}
