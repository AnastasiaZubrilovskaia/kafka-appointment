package com.example.appointment_data_service.repository;

import com.example.appointment_data_service.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

    // 1. количество записей ко врачу по дням
    @Query("""
        SELECT FUNCTION('DATE', a.appointmentTime),
               a.doctor.id,
               COUNT(a)
        FROM Appointment a
        GROUP BY FUNCTION('DATE', a.appointmentTime), a.doctor.id
        ORDER BY FUNCTION('DATE', a.appointmentTime)
    """)
    List<Object[]> countAppointmentsByDoctorByDay();

    // 2. Топ-10 пациентов
    @Query(value = """
        SELECT a.patient_id, COUNT(*)
        FROM appointments a
        GROUP BY a.patient_id
        ORDER BY COUNT(*) DESC
        LIMIT 10
    """, nativeQuery = true)
    List<Object[]> topPatients();

    // 3. Топ-10 врачей
    @Query(value = """
        SELECT a.doctor_id, COUNT(*)
        FROM appointments a
        GROUP BY a.doctor_id
        ORDER BY COUNT(*) DESC
        LIMIT 10
    """, nativeQuery = true)
    List<Object[]> topDoctors();
}