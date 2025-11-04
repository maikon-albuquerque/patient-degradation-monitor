-- schema.sql
CREATE TABLE PATIENT (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE VITAL_SIGNS (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    timestamp TIMESTAMP NOT NULL,
    heart_rate INT,
    systolic_pressure INT,
    diastolic_pressure INT,
    oxygen_saturation DOUBLE,
    FOREIGN KEY (patient_id) REFERENCES PATIENT(id)
);
