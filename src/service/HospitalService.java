
package service;

import model.Patient;
import model.Doctor;
import model.Appointment;
import repository.HospitalRepository;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class HospitalService {

    private final HospitalRepository repository;

    public HospitalService(HospitalRepository repository) {
        this.repository = repository;
    }

    // Register a new patient
    public void registerPatient(Patient patient) throws IOException {

        Map<String, Patient> patients = repository.getPatients();

        if (patients.containsKey(patient.getPatientId())) {
            throw new IllegalArgumentException("Patient ID already exists.");
        }

        patients.put(patient.getPatientId(), patient);
        repository.savePatients();
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        return new ArrayList<>(repository.getPatients().values());
    }

    // Get all doctors
    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(repository.getDoctors().values());
    }

    // Find doctors by specialization
    public List<Doctor> getDoctorsBySpecialization(String specialization) {

        List<Doctor> result = new ArrayList<>();

        for (Doctor doctor : repository.getDoctors().values()) {
            if (doctor.getSpecialization().equalsIgnoreCase(specialization)) {
                result.add(doctor);
            }
        }

        return result;
    }

    // Book a new appointment
    public void bookAppointment(Appointment appointment) throws IOException {

        Map<String, Appointment> appointments =
            repository.getAppointments();

        if (appointments.containsKey(appointment.getAppointmentId())) {
            throw new IllegalArgumentException("Appointment ID already exists.");
        }

        if (!repository.getPatients().containsKey(appointment.getPatientId())) {
            throw new IllegalArgumentException("Patient not found.");
        }

        if (!repository.getDoctors().containsKey(appointment.getDoctorId())) {
            throw new IllegalArgumentException("Doctor not found.");
        }

        if (!appointment.getAppointmentDateTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Cannot book an appointment in the past.");
        }

        checkDoctorAvailability(
            appointment.getDoctorId(),
            appointment.getAppointmentDateTime(),
            null
        );

        appointments.put(appointment.getAppointmentId(), appointment);
        repository.saveAppointments();
    }

    // Prevent double booking
    private void checkDoctorAvailability(
            String doctorId,
            LocalDateTime dateTime,
            String ignoredAppointmentId) {

        for (Appointment existing : repository.getAppointments().values()) {

            if (existing.getStatus().equals("BOOKED")
                    && existing.getDoctorId().equals(doctorId)
                    && existing.getAppointmentDateTime().equals(dateTime)
                    && !existing.getAppointmentId().equals(ignoredAppointmentId)) {

                throw new IllegalArgumentException(
                    "This doctor already has an appointment at that time."
                );
            }
        }
    }

    // Reschedule an appointment
    public void rescheduleAppointment(
            String appointmentId,
            LocalDateTime newDateTime) throws IOException {

        Appointment appointment =
            repository.getAppointments().get(appointmentId);

        if (appointment == null) {
            throw new IllegalArgumentException("Appointment not found.");
        }

        if (appointment.getStatus().equals("CANCELLED")) {
            throw new IllegalArgumentException("Cannot reschedule a cancelled appointment.");
        }

        if (!newDateTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Cannot reschedule to a past date.");
        }

        checkDoctorAvailability(
            appointment.getDoctorId(),
            newDateTime,
            appointmentId
        );

        appointment.setAppointmentDateTime(newDateTime);
        repository.saveAppointments();
    }

    // Cancel an appointment
    public void cancelAppointment(String appointmentId) throws IOException {

        Appointment appointment =
            repository.getAppointments().get(appointmentId);

        if (appointment == null) {
            throw new IllegalArgumentException("Appointment not found.");
        }

        if (appointment.getStatus().equals("CANCELLED")) {
            throw new IllegalArgumentException("Appointment is already cancelled.");
        }

        appointment.setStatus("CANCELLED");
        repository.saveAppointments();
    }

    // View all appointments
    public List<Appointment> getAllAppointments() {
        return new ArrayList<>(
            repository.getAppointments().values()
        );
    }
}
