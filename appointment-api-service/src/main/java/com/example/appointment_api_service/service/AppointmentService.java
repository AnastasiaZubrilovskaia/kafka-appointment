package com.example.appointment_api_service.service;

import com.example.appointment_api_service.dto.AppointmentRequest;
import com.example.appointment_api_service.kafka.AppointmentProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentProducer producer;

    public void sendToKafka(AppointmentRequest request) {
        producer.send(request);
    }
}
