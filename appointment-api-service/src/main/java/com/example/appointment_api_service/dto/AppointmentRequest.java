package com.example.appointment_api_service.dto;

import lombok.Data;

@Data
public class AppointmentRequest {
    private Integer doctorId;
    private Integer patientId;
    private String appointmentTime;
}
