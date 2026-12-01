
package repository;

import model.Patient;
import model.Doctor;
import model.Appointment;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

public class HospitalRepository {

    private final Path dataFolder = Path.of("data");

    private final Path patientsFile = dataFolder.resolve("patients.csv");
    private final Path doctorsFile = dataFolder.resolve("doctors.csv");
    private final Path appointmentsFile = dataFolder.resolve("appointments.csv");

    private final Map<String, Patient> patients = new LinkedHashMap<>();
    private final Map<String, Doctor> doctors = new LinkedHashMap<>();
    private final Map<String, Appointment> appointments = new LinkedHashMap<>();

    public HospitalRepository() throws IOException {
        Files.createDirectories(dataFolder);

        createFileIfMissing(patientsFile);
        createFileIfMissing(doctorsFile);
        createFileIfMissing(appointmentsFile);

        loadPatients();
        loadDoctors();
        loadAppointments();
    }

    private void createFileIfMissing(Path file) throws IOException {
        if (Files.notExists(file)) {
            Files.createFile(file);
        }
    }

    private void loadPatients() throws IOException {
        for (String line : Files.readAllLines(patientsFile)) {
            if (line.isBlank()) continue;

            String[] p = line.split("\\|", -1);
            if (p.length != 5) continue;

            Patient patient = new Patient(
                p[0], p[1], Integer.parseInt(p[2]), p[3], p[4]
            );
            patients.put(patient.getPatientId(), patient);
        }
    }

    private void loadDoctors() throws IOException {
        for (String line : Files.readAllLines(doctorsFile)) {
            if (line.isBlank()) continue;

            String[] d = line.split("\\|", -1);
            if (d.length != 4) continue;

            Doctor doctor = new Doctor(d[0], d[1], d[2], d[3]);
            doctors.put(doctor.getDoctorId(), doctor);
        }
    }

    private void loadAppointments() throws IOException {
        for (String line : Files.readAllLines(appointmentsFile)) {
            if (line.isBlank()) continue;

            String[] a = line.split("\\|", -1);
            if (a.length != 5) continue;

            Appointment appointment = new Appointment(
                a[0],
                a[1],
                a[2],
                LocalDateTime.parse(a[3]),
                a[4]
            );
            appointments.put(appointment.getAppointmentId(), appointment);
        }
    }

    public Map<String, Patient> getPatients() {
        return patients;
    }

    public Map<String, Doctor> getDoctors() {
        return doctors;
    }

    public Map<String, Appointment> getAppointments() {
        return appointments;
    }

    public void savePatients() throws IOException {
        StringBuilder data = new StringBuilder();

        for (Patient p : patients.values()) {
            data.append(p.getPatientId()).append("|")
                .append(p.getName()).append("|")
                .append(p.getAge()).append("|")
                .append(p.getGender()).append("|")
                .append(p.getPhoneNumber()).append("\n");
        }

        Files.writeString(patientsFile, data.toString(),
            StandardOpenOption.CREATE,
            StandardOpenOption.TRUNCATE_EXISTING);
    }

    public void saveDoctors() throws IOException {
        StringBuilder data = new StringBuilder();

        for (Doctor d : doctors.values()) {
            data.append(d.getDoctorId()).append("|")
                .append(d.getName()).append("|")
                .append(d.getSpecialization()).append("|")
                .append(d.getPhoneNumber()).append("\n");
        }

        Files.writeString(doctorsFile, data.toString(),
            StandardOpenOption.CREATE,
            StandardOpenOption.TRUNCATE_EXISTING);
    }

    public void saveAppointments() throws IOException {
        StringBuilder data = new StringBuilder();

        for (Appointment a : appointments.values()) {
            data.append(a.getAppointmentId()).append("|")
                .append(a.getPatientId()).append("|")
                .append(a.getDoctorId()).append("|")
                .append(a.getAppointmentDateTime()).append("|")
                .append(a.getStatus()).append("\n");
        }

        Files.writeString(appointmentsFile, data.toString(),
            StandardOpenOption.CREATE,
            StandardOpenOption.TRUNCATE_EXISTING);
    }
}
