package com.cg.dto;

public class AppointmentEvent {

    private String event;
    private String patientId;
    private String doctorId;
    private String date;

    public AppointmentEvent() {}

    public String getEvent() { return event; }
    public void setEvent(String event) { this.event = event; }

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}