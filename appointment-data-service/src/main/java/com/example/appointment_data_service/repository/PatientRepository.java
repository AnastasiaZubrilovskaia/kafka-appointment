package com.example.appointment_data_service.repository;

import com.example.appointment_data_service.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
}