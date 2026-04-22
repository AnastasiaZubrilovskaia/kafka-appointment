package com.example.appointment_data_service.dto;

import java.time.LocalDate;

public record DoctorDayReport(
        LocalDate date,
        Integer doctorId,
        Long count
) { }
