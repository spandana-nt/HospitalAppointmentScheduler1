
package ui;

import model.Patient;
import model.Appointment;
import model.Doctor;
import repository.HospitalRepository;
import service.HospitalService;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static HospitalService service;

    public static void main(String[] args) {

        try {
            HospitalRepository repository = new HospitalRepository();
            service = new HospitalService(repository);

            System.out.println("====================================");
            System.out.println(" HOSPITAL APPOINTMENT SCHEDULER");
            System.out.println("====================================");

            boolean running = true;

            while (running) {
                showMenu();

                System.out.print("Enter your choice: ");
                String choice = scanner.nextLine().trim();

                try {
                    switch (choice) {
                        case "1":
                            registerPatient();
                            break;

                        case "2":
                            viewPatients();
                            break;

                        case "3":
                            viewDoctors();
                            break;

                        case "4":
                            searchDoctors();
                            break;

                        case "5":
                            bookAppointment();
                            break;

                        case "6":
                            rescheduleAppointment();
                            break;

                        case "7":
                            cancelAppointment();
                            break;

                        case "8":
                            viewAppointments();
                            break;

                        case "0":
                            running = false;
                            System.out.println("Thank you for using the system!");
                            break;

                        default:
                            System.out.println("Invalid choice. Please try again.");
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());

                } catch (DateTimeParseException e) {
                    System.out.println(
                        "Invalid date/time format. Use yyyy-MM-dd HH:mm"
                    );

                } catch (Exception e) {
                    System.out.println("Operation failed: " + e.getMessage());
                }
            }

        } catch (Exception e) {
            System.out.println("Unable to start application: " + e.getMessage());
        }

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n------------- MAIN MENU -------------");
        System.out.println("1. Register Patient");
        System.out.println("2. View Patients");
        System.out.println("3. View Doctors");
        System.out.println("4. Search Doctors by Specialization");
        System.out.println("5. Book Appointment");
        System.out.println("6. Reschedule Appointment");
        System.out.println("7. Cancel Appointment");
        System.out.println("8. View Appointments");
        System.out.println("0. Exit");
        System.out.println("-------------------------------------");
    }

    private static void registerPatient() throws Exception {

        System.out.println("\n--- Patient Registration ---");

        System.out.print("Patient ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Patient Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Gender: ");
        String gender = scanner.nextLine().trim();

        System.out.print("Phone Number (10 digits): ");
        String phone = scanner.nextLine().trim();

        Patient patient = new Patient(id, name, age, gender, phone);

        service.registerPatient(patient);

        System.out.println("Patient registered successfully!");
    }

    private static void viewPatients() {

        System.out.println("\n--- Registered Patients ---");

        List<Patient> patients = service.getAllPatients();

        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        for (Patient patient : patients) {
            patient.displayDetails();
            System.out.println("-------------------------");
        }
    }

    private static void viewDoctors() {

        System.out.println("\n--- Doctor Directory ---");

        List<Doctor> doctors = service.getAllDoctors();

        if (doctors.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }

        for (Doctor doctor : doctors) {
            doctor.displayDetails();
            System.out.println("-------------------------");
        }
    }

    private static void searchDoctors() {

        System.out.print("Enter specialization (e.g. Cardiology): ");
        String specialization = scanner.nextLine().trim();

        List<Doctor> doctors =
            service.getDoctorsBySpecialization(specialization);

        if (doctors.isEmpty()) {
            System.out.println("No doctors found for this specialization.");
            return;
        }

        System.out.println("\n--- Matching Doctors ---");

        for (Doctor doctor : doctors) {
            doctor.displayDetails();
            System.out.println("-------------------------");
        }
    }

    private static void bookAppointment() throws Exception {

        System.out.println("\n--- Book Appointment ---");

        System.out.print("Appointment ID: ");
        String appointmentId = scanner.nextLine().trim();

        System.out.print("Patient ID: ");
        String patientId = scanner.nextLine().trim();

        System.out.print("Doctor ID: ");
        String doctorId = scanner.nextLine().trim();

        System.out.print("Appointment Date and Time (yyyy-MM-dd HH:mm): ");
        LocalDateTime dateTime = LocalDateTime.parse(
            scanner.nextLine().trim().replace(" ", "T")
        );

        Appointment appointment = new Appointment(
            appointmentId,
            patientId,
            doctorId,
            dateTime,
            "BOOKED"
        );

        service.bookAppointment(appointment);

        System.out.println("Appointment booked successfully!");
    }

    private static void rescheduleAppointment() throws Exception {

        System.out.println("\n--- Reschedule Appointment ---");

        System.out.print("Appointment ID: ");
        String appointmentId = scanner.nextLine().trim();

        System.out.print("New Date and Time (yyyy-MM-dd HH:mm): ");
        LocalDateTime newDateTime = LocalDateTime.parse(
            scanner.nextLine().trim().replace(" ", "T")
        );

        service.rescheduleAppointment(appointmentId, newDateTime);

        System.out.println("Appointment rescheduled successfully!");
    }

    private static void cancelAppointment() throws Exception {

        System.out.println("\n--- Cancel Appointment ---");

        System.out.print("Appointment ID: ");
        String appointmentId = scanner.nextLine().trim();

        service.cancelAppointment(appointmentId);

        System.out.println("Appointment cancelled successfully!");
    }

    private static void viewAppointments() {

        System.out.println("\n--- Appointment Schedule ---");

        List<Appointment> appointments = service.getAllAppointments();

        if (appointments.isEmpty()) {
            System.out.println("No appointments available.");
            return;
        }

        for (Appointment appointment : appointments) {
            appointment.displayDetails();
            System.out.println("-------------------------");
        }
    }
}
