
package model;

public class Doctor {

    private String doctorId;
    private String name;
    private String specialization;
    private String phoneNumber;

    public Doctor(String doctorId, String name,
                  String specialization, String phoneNumber) {

        if (doctorId == null || doctorId.isBlank()) {
            throw new IllegalArgumentException(
                "Doctor ID is required."
            );
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Doctor name is required."
            );
        }

        if (specialization == null ||
                specialization.isBlank()) {
            throw new IllegalArgumentException(
                "Specialization is required."
            );
        }

        if (phoneNumber == null ||
                !phoneNumber.matches("[0-9]{10}")) {
            throw new IllegalArgumentException(
                "Phone number must contain 10 digits."
            );
        }

        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.phoneNumber = phoneNumber;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void displayDetails() {
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Doctor Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Phone: " + phoneNumber);
    }
}
