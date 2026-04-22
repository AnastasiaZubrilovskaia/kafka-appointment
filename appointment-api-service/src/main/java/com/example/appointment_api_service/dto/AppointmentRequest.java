package com.example.appointment_api_service.dto;

import lombok.Data;

@Data
public class AppointmentRequest {
    private Long doctorId;
    private Long patientId;
    private String appointmentTime;
}
