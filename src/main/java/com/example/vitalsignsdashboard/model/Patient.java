package com.example.vitalsignsdashboard.model;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "PATIENT")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @OrderBy("timestamp DESC")
    private List<VitalSign> vitalSigns;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<VitalSign> getVitalSigns() {
        return vitalSigns;
    }

    public void setVitalSigns(List<VitalSign> vitalSigns) {
        this.vitalSigns = vitalSigns;
    }

    public VitalSign getLatestVitalSign() {
        if (vitalSigns == null || vitalSigns.isEmpty()) {
            return null;
        }
        return vitalSigns.get(0);
    }

    public boolean isCritical() {
        VitalSign latestVitalSign = getLatestVitalSign();
        if (latestVitalSign == null) {
            return false;
        }
        return latestVitalSign.getHeartRate() < 60 || latestVitalSign.getHeartRate() > 100 ||
               latestVitalSign.getSystolicPressure() < 90 || latestVitalSign.getSystolicPressure() > 140 ||
               latestVitalSign.getOxygenSaturation() < 90;
    }
}
