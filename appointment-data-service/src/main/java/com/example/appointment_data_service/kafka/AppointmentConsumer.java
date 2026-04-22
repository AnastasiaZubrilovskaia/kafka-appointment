package com.example.appointment_data_service.kafka;

import com.example.appointment_data_service.dto.AppointmentRequest;
import com.example.appointment_data_service.entity.Appointment;
import com.example.appointment_data_service.entity.Doctor;
import com.example.appointment_data_service.entity.Patient;
import com.example.appointment_data_service.repository.AppointmentRepository;
import com.example.appointment_data_service.repository.DoctorRepository;
import com.example.appointment_data_service.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class AppointmentConsumer {
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @KafkaListener(topics = "appointments", groupId = "data-service")
    public void consume(AppointmentRequest request) {

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow();

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow();

        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setAppointmentTime(LocalDateTime.parse(request.getAppointmentTime()));

        appointmentRepository.save(appointment);
    }
}