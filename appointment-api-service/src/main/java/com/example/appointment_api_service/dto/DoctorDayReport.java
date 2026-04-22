package com.example.appointment_api_service.dto;

import java.time.LocalDate;

public record DoctorDayReport(
        LocalDate date,
        Integer doctorId,
        Long count
) { }
