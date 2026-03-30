package com.semana3.med_appointment.models;

public class MedicalAppointment {
    private Long id;
    private String patient;
    private String specialist;
    private String dateAptm; // Format YYYY-MM-DD
    private String timeAptm;  // Format HH:MM
    private boolean active;

    public MedicalAppointment(Long id, String patient, String specialist, String dateAptm, String timeAptm, boolean active) {
        this.id = id;
        this.patient = patient;
        this.specialist = specialist;
        this.dateAptm = dateAptm;
        this.timeAptm = timeAptm;
        this.active = active;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPatient() { return patient; }
    public void setPatient(String patient) { this.patient = patient; }
    public String getSpecialist() { return specialist; }
    public void setSpecialist(String specialist) { this.specialist = specialist; }
    public String getDateAptm() { return dateAptm; }
    public void setDateAptm(String dateAptm) { this.dateAptm = dateAptm; }
    public String getTimeAptm() { return timeAptm; }
    public void setTimeAptm(String timeAptm) { this.timeAptm = timeAptm; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

}
