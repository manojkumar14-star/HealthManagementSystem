package com.health;

public class Test {

}
//hcms
import java.util.*;

public class HealthCareManagementSystem {
    private static Scanner scanner = new Scanner(System.in);

    // Repositories
    private static Map<String, Patient> patients = new LinkedHashMap<>();
    private static Map<String, Doctor> doctors = new LinkedHashMap<>();
    private static Map<String, Appointment> appointments = new LinkedHashMap<>();

    // ID counters
    private static int patientCounter = 1000;
    private static int doctorCounter = 2000;
    private static int appointmentCounter = 3000;

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option (1-6): ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    registerNewPatient();
                    break;
                case "2":
                    addDoctorAndSchedule();
                    break;
                case "3":
                    bookAppointment();
                    break;
                case "4":
                    viewPatientMedicalHistory();
                    break;
                case "5":
                    generateConsultationReport();
                    break;
                case "6":
                    System.out.println("Exiting. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== Health Care Management System ===");
        System.out.println("1. Register new patient");
        System.out.println("2. Add doctors and their schedules");
        System.out.println("3. Book an appointment");
        System.out.println("4. View patient medical history");
        System.out.println("5. Generate consultation report");
        System.out.println("6. Exit");
    }

    // 1. Register new patient
    private static void registerNewPatient() {
        System.out.println("--- Register New Patient ---");
        System.out.print("Full name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Age: ");
        int age = safeParseInt(scanner.nextLine().trim(), 0);
        System.out.print("Gender: ");
        String gender = scanner.nextLine().trim();
        System.out.print("Contact number: ");
        String contact = scanner.nextLine().trim();

        String id = "P" + (++patientCounter);
        Patient p = new Patient(id, name, age, gender, contact);
        patients.put(id, p);
        System.out.println("Patient registered with ID: " + id);
    }

    // 2. Add doctor and schedule
    private static void addDoctorAndSchedule() {
        System.out.println("--- Add Doctor & Schedule ---");
        System.out.print("Doctor name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Specialization: ");
        String specialization = scanner.nextLine().trim();

        String id = "D" + (++doctorCounter);
        Doctor d = new Doctor(id, name, specialization);

        System.out.println("Enter available slots (e.g. 2025-09-18 10:00). Empty line to finish:");
        while (true) {
            String slot = scanner.nextLine().trim();
            if (slot.isEmpty()) break;
            d.addAvailableSlot(slot);
        }

        doctors.put(id, d);
        System.out.println("Doctor added with ID: " + id);
    }

    // 3. Book appointment
    private static void bookAppointment() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        System.out.println("Patients:");
        for (Patient p : patients.values()) {
            System.out.println(p.getId() + " : " + p.getName());
        }
        System.out.print("Enter patient ID: ");
        String pid = scanner.nextLine().trim();
        Patient patient = patients.get(pid);
        if (patient == null) {
            System.out.println("Invalid patient.");
            return;
        }

        System.out.println("Doctors & slots:");
        for (Doctor d : doctors.values()) {
            System.out.println(d.getId() + " : " + d.getName() + " (" + d.getSpecialization() + ")");
            for (String s : d.getAvailableSlots()) {
                System.out.println("   - " + s);
            }
        }
        System.out.print("Enter doctor ID: ");
        String did = scanner.nextLine().trim();
        Doctor doctor = doctors.get(did);
        if (doctor == null) {
            System.out.println("Invalid doctor.");
            return;
        }

        System.out.print("Enter slot: ");
        String slot = scanner.nextLine().trim();
        if (!doctor.getAvailableSlots().contains(slot)) {
            System.out.println("Slot not available.");
            return;
        }

        String aid = "A" + (++appointmentCounter);
        Appointment app = new Appointment(aid, pid, did, slot);
        appointments.put(aid, app);
        doctor.removeAvailableSlot(slot);

        System.out.println("Appointment booked! ID: " + aid);
    }

    // 4. View medical history
    private static void viewPatientMedicalHistory() {
        System.out.print("Enter patient ID: ");
        String pid = scanner.nextLine().trim();
        Patient patient = patients.get(pid);
        if (patient == null) {
            System.out.println("Not found.");
            return;
        }

        if (patient.getMedicalHistory().isEmpty()) {
            System.out.println("No history.");
            return;
        }

        for (ConsultationReport r : patient.getMedicalHistory()) {
            System.out.println("Report " + r.getReportId() + " | Date: " + r.getDate());
            System.out.println("Doctor: " + r.getDoctorId());
            System.out.println("Notes: " + r.getNotes());
            System.out.println("Prescription: " + r.getPrescription());
            System.out.println("--------------------------");
        }
    }

    // 5. Generate consultation report
    private static void generateConsultationReport() {
        System.out.print("Enter appointment ID: ");
        String aid = scanner.nextLine().trim();
        Appointment app = appointments.get(aid);
        if (app == null) {
            System.out.println("Not found.");
            return;
        }

        Patient patient = patients.get(app.getPatientId());
        Doctor doctor = doctors.get(app.getDoctorId());

        System.out.print("Enter notes: ");
        String notes = scanner.nextLine().trim();
        System.out.print("Enter prescription: ");
        String pres = scanner.nextLine().trim();

        String rid = "R" + System.currentTimeMillis();
        ConsultationReport report = new ConsultationReport(rid, app.getSlot(), doctor.getId(), notes, pres);
        patient.addReport(report);

        System.out.println("Report added with ID: " + rid);
        appointments.remove(aid);
    }

    private static int safeParseInt(String s, int def) {
        try { return Integer.parseInt(s); }
        catch (Exception e) { return def; }
    }
}
//appointment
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
//doctor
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
//patient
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
//reoort
public class ConsultationReport {
    private String reportId;
    private String date;
    private String doctorId;
    private String notes;
    private String prescription;

    public ConsultationReport(String reportId, String date, String doctorId, String notes, String prescription) {
        this.reportId = reportId;
        this.date = date;
        this.doctorId = doctorId;
        this.notes = notes;
        this.prescription = prescription;
    }

    public String getReportId() { return reportId; }
    public String getDate() { return date; }
    public String getDoctorId() { return doctorId; }
    public String getNotes() { return notes; }
    public String getPrescription() { return prescription; }
}