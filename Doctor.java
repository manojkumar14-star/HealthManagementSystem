package com.health;
import java.util.*;
public class Doctor {
	 private String id;
	    private String name;
	    private String specialization;
	    private List<String> availableSlots = new ArrayList<>();

	    public Doctor(String id, String name, String specialization) {
	        this.id = id;
	        this.name = name;
	        this.specialization = specialization;
	    }

	    public String getId() { return id; }
	    public String getName() { return name; }
	    public String getSpecialization() { return specialization; }

	    public List<String> getAvailableSlots() {
	        return availableSlots;
	    }

	    public void addAvailableSlot(String slot) {
	        availableSlots.add(slot);
	    }

	    public void removeAvailableSlot(String slot) {
	        availableSlots.remove(slot);
	    }

}
