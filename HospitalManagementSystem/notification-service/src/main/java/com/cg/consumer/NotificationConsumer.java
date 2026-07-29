package com.cg.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.cg.dto.AppointmentEvent;
import com.cg.dto.BillingEvent;
import com.cg.dto.PrescriptionEvent;

@Component
public class NotificationConsumer {

    @RabbitListener(queues = "appointment.queue")
    public void appointmentListener(AppointmentEvent event) {

        System.out.println("\n📅 APPOINTMENT EVENT RECEIVED");
        System.out.println("Patient ID: " + event.getPatientId());
        System.out.println("Doctor ID: " + event.getDoctorId());
        System.out.println("Date: " + event.getDate());

        System.out.println("📧 Email sent for Appointment!\n");
    }

    @RabbitListener(queues = "billing.queue")
    public void billingListener(BillingEvent event) {

        System.out.println("\n💰 BILLING EVENT RECEIVED");
        System.out.println("Patient ID: " + event.getPatientId());
        System.out.println("Total Amount: " + event.getTotalAmount());

        System.out.println("📧 Billing notification sent!\n");
    }

    @RabbitListener(queues = "prescription.queue")
    public void prescriptionListener(PrescriptionEvent event) {

        System.out.println("\n💊 PRESCRIPTION EVENT RECEIVED");
        System.out.println("Patient ID: " + event.getPatientId());
        System.out.println("Medicine: " + event.getMedicine());

        System.out.println("📧 Prescription notification sent!\n");
    }
}