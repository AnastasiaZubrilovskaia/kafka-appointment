package com.example.appointment_api_service.controller;

import com.example.appointment_api_service.dto.AppointmentRequest;
import com.example.appointment_api_service.dto.DoctorDayReport;
import com.example.appointment_api_service.dto.TopDoctorReport;
import com.example.appointment_api_service.dto.TopPatientReport;
import com.example.appointment_api_service.service.AppointmentService;
import com.example.appointment_api_service.service.DataServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService service;
    private final DataServiceClient client;

    @PostMapping
    public String create(@RequestBody AppointmentRequest request) {
        service.sendToKafka(request);
        return "Appointment sent to Kafka";
    }

    @GetMapping("/search")
    public String search() {
        return client.search();
    }

    @GetMapping("/reports/by-days")
    public List<DoctorDayReport> byDays() {
        return client.byDays();
    }

    @GetMapping("/reports/top-doctors")
    public List<TopDoctorReport> topDoctors() {
        return client.topDoctors();
    }

    @GetMapping("/reports/top-patients")
    public List<TopPatientReport> topPatients() {
        return client.topPatients();
    }
}