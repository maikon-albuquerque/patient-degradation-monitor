package com.example.vitalsignsdashboard.repository;

import com.example.vitalsignsdashboard.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query("SELECT DISTINCT p FROM Patient p LEFT JOIN FETCH p.vitalSigns")
    List<Patient> findAllWithVitalSigns();
}
