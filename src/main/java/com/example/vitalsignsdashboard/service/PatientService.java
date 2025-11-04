package com.example.vitalsignsdashboard.service;

import com.example.vitalsignsdashboard.model.Patient;
import com.example.vitalsignsdashboard.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    public List<Patient> getAllPatients() {
        return patientRepository.findAllWithVitalSigns();
    }
}
