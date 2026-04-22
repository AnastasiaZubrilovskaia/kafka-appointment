package com.example.appointment_data_service.controller;

import com.example.appointment_data_service.dto.DoctorDayReport;
import com.example.appointment_data_service.dto.TopDoctorReport;
import com.example.appointment_data_service.dto.TopPatientReport;
import com.example.appointment_data_service.entity.Appointment;
import com.example.appointment_data_service.service.AppointmentService;
import com.example.appointment_data_service.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/internal")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService service;
    private final ReportService reportService;

    @GetMapping("/search")
    public List<Appointment> search() {
        return service.findAll();
    }

    @GetMapping("/reports/by-days")
    public List<DoctorDayReport> byDays() {
        return reportService.appointmentsByDoctorByDay();
    }

    @GetMapping("/reports/top-patients")
    public List<TopPatientReport> topPatients() {
        return reportService.topPatients();
    }

    @GetMapping("/reports/top-doctors")
    public List<TopDoctorReport> topDoctors() {
        return reportService.topDoctors();
    }
}