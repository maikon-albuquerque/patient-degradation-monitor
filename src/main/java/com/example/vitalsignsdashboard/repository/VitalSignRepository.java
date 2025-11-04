package com.example.vitalsignsdashboard.repository;

import com.example.vitalsignsdashboard.model.VitalSign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VitalSignRepository extends JpaRepository<VitalSign, Long> {
}
