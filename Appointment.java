package com.health;

public class Appointment {
	 private String id;
	    private String patientId;
	    private String doctorId;
	    private String slot;

	    public Appointment(String id, String patientId, String doctorId, String slot) {
	        this.id = id;
	        this.patientId = patientId;
	        this.doctorId = doctorId;
	        this.slot = slot;
	    }

	    public String getId() { return id; }
	    public String getPatientId() { return patientId; }
	    public String getDoctorId() { return doctorId; }
	    public String getSlot() { return slot; }
	}


