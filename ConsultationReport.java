package com.health;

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


