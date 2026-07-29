package com.cg.dto;

import java.io.Serializable;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentEvent implements Serializable{

    private String event;
    private String patientId;
    private String doctorId;
    private String date;
	public AppointmentEvent(String event, String patientId, String doctorId, String date) {
		super();
		this.event = event;
		this.patientId = patientId;
		this.doctorId = doctorId;
		this.date = date;
	}
	public AppointmentEvent() {
		
	}
	public String getEvent() {
		return event;
	}
	public void setEvent(String event) {
		this.event = event;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	
    
}