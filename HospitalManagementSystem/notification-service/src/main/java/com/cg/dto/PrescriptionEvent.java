package com.cg.dto;

public class PrescriptionEvent {

    private String patientId;
    private String medicine;

    public PrescriptionEvent() {}

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getMedicine() { return medicine; }
    public void setMedicine(String medicine) { this.medicine = medicine; }
}