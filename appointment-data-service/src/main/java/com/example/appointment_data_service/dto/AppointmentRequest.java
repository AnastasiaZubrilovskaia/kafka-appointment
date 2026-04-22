package com.example.appointment_data_service.dto;


import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class AppointmentRequest {
    private Integer doctorId;
    private Integer patientId;
    private String appointmentTime;
}
