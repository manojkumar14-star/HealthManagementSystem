package com.health;
import java.util.*;
public class Patient {
	 private String id;
	    private String name;
	    private int age;
	    private String gender;
	    private String contact;
	    private List<ConsultationReport> medicalHistory = new ArrayList<>();

	    public Patient(String id, String name, int age, String gender, String contact) {
	        this.id = id;
	        this.name = name;
	        this.age = age;
	        this.gender = gender;
	        this.contact = contact;
	    }

	    public String getId() { return id; }
	    public String getName() { return name; }

	    public void addReport(ConsultationReport r) {
	        medicalHistory.add(r);
	    }

	    public List<ConsultationReport> getMedicalHistory() {
	        return medicalHistory;
	    }
	}
	

