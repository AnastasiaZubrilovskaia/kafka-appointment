package com.example.appointment_data_service.service;

import com.example.appointment_data_service.dto.DoctorDayReport;
import com.example.appointment_data_service.dto.TopDoctorReport;
import com.example.appointment_data_service.dto.TopPatientReport;
import com.example.appointment_data_service.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final AppointmentRepository repository;

    public List<DoctorDayReport> appointmentsByDoctorByDay() {
        return repository.countAppointmentsByDoctorByDay()
                .stream()
                .map(r -> new DoctorDayReport(
                        ((java.sql.Date) r[0]).toLocalDate(),
                        (Integer) r[1],
                        (Long) r[2]
                ))
                .toList();
    }

    public List<TopDoctorReport> topDoctors() {
        return repository.topDoctors()
                .stream()
                .map(r -> new TopDoctorReport(
                        (Integer) r[0],
                        ((Number) r[1]).longValue()
                ))
                .toList();

    }
    public List<TopPatientReport> topPatients() {
        return repository.topPatients()
                .stream()
                .map(r -> new TopPatientReport(
                        (Integer) r[0],
                        ((Number) r[1]).longValue()
                ))
                .toList();
    }
}
