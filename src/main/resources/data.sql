-- data.sql
INSERT INTO PATIENT (name) VALUES ('John Doe'), ('Jane Smith'), ('Peter Jones');

INSERT INTO VITAL_SIGNS (patient_id, timestamp, heart_rate, systolic_pressure, diastolic_pressure, oxygen_saturation) VALUES
(1, '2023-10-27 10:00:00', 75, 120, 80, 98.5),
(1, '2023-10-27 10:05:00', 78, 122, 81, 98.6),
(2, '2023-10-27 10:00:00', 85, 130, 85, 97.5),
(2, '2023-10-27 10:05:00', 88, 132, 86, 97.6),
(3, '2023-10-27 10:00:00', 60, 110, 70, 99.0),
(3, '2023-10-27 10:05:00', 62, 112, 71, 99.1);
