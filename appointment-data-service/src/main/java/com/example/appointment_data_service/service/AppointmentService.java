package com.example.appointment_data_service.service;

import com.example.appointment_data_service.entity.Appointment;
import com.example.appointment_data_service.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository repository;

    public List<Appointment> findAll() {
        return repository.findAll();
    }

}
