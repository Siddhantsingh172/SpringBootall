package com.cg.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.cg.dto.AppointmentEvent;
import com.cg.publisher.AppointmentPublisher;

@Service
public class AppointmentService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private AppointmentPublisher publisher;

    public String bookAppointment() {

        // Call Patient Service
        String patient = restTemplate.getForObject(
                "http://localhost:8081/api/patients/1",
                String.class
        );
        if (patient == null) {
            throw new RuntimeException("Patient not found");
        }

        // Call Doctor Service
        String doctor = restTemplate.getForObject(
                "http://localhost:8082/api/doctors/1",
                String.class
        );

        // Publish Event
        AppointmentEvent event = new AppointmentEvent(
                "appointment.created",
                "1",
                "1",
                "2026-04-15"
        );

        publisher.sendEvent(event);

        return "Appointment Booked Successfully!";
    }
}