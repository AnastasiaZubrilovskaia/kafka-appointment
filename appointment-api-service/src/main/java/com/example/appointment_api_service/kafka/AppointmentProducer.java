package com.example.appointment_api_service.kafka;

import com.example.appointment_api_service.dto.AppointmentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class AppointmentProducer {

    private final KafkaTemplate<String, AppointmentRequest> kafkaTemplate;

    private static final String TOPIC = "appointments";

    public void send(AppointmentRequest request) {
        kafkaTemplate.send(TOPIC, String.valueOf(request.getDoctorId()), request);
    }
}