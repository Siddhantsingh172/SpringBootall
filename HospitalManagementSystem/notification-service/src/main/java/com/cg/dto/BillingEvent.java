package com.cg.dto;

public class BillingEvent {

    private String patientId;
    private double totalAmount;

    public BillingEvent() {}

    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}