package com.example.appointment_api_service.service;

import com.example.appointment_api_service.dto.DoctorDayReport;
import com.example.appointment_api_service.dto.TopDoctorReport;
import com.example.appointment_api_service.dto.TopPatientReport;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class DataServiceClient {

    private final WebClient webClient =
            WebClient.create("http://data-service:8081");

    public String search() {
        return webClient.get()
                .uri("/internal/search")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    public List<DoctorDayReport> byDays() {
        return webClient.get()
                .uri("/internal/reports/by-days")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<DoctorDayReport>>() {})
                .block();
    }

    public List<TopDoctorReport> topDoctors() {
        return webClient.get()
                .uri("/internal/reports/top-doctors")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<TopDoctorReport>>() {})
                .block();
    }

    public List<TopPatientReport> topPatients() {
        return webClient.get()
                .uri("/internal/reports/top-patients")
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<TopPatientReport>>() {})
                .block();
    }
}