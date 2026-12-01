
package model;

import java.time.LocalDateTime;

public class Appointment {

    private String appointmentId;
    private String patientId;
    private String doctorId;
    private LocalDateTime appointmentDateTime;
    private String status;

    public Appointment(String appointmentId,
                       String patientId,
                       String doctorId,
                       LocalDateTime appointmentDateTime,
                       String status) {

        if (appointmentId == null || appointmentId.isBlank()) {
            throw new IllegalArgumentException("Appointment ID is required.");
        }

        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("Patient ID is required.");
        }

        if (doctorId == null || doctorId.isBlank()) {
            throw new IllegalArgumentException("Doctor ID is required.");
        }

        if (appointmentDateTime == null) {
            throw new IllegalArgumentException("Appointment date and time are required.");
        }

        if (!"BOOKED".equals(status) && !"CANCELLED".equals(status)) {
            throw new IllegalArgumentException("Invalid appointment status.");
        }

        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDateTime = appointmentDateTime;
        this.status = status;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        if (appointmentDateTime == null) {
            throw new IllegalArgumentException("Appointment date and time are required.");
        }
        this.appointmentDateTime = appointmentDateTime;
    }

    public void setStatus(String status) {
        if (!"BOOKED".equals(status) && !"CANCELLED".equals(status)) {
            throw new IllegalArgumentException("Invalid appointment status.");
        }
        this.status = status;
    }

    public void displayDetails() {
        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient ID: " + patientId);
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Date & Time: " + appointmentDateTime);
        System.out.println("Status: " + status);
    }
}
