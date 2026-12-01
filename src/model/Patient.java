
package model;

public class Patient {

    private String patientId;
    private String name;
    private int age;
    private String gender;
    private String phoneNumber;

    public Patient(String patientId, String name,
                   int age, String gender, String phoneNumber) {

        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException(
                "Patient ID is required."
            );
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Patient name is required."
            );
        }

        if (age <= 0 || age > 120) {
            throw new IllegalArgumentException(
                "Please enter a valid age."
            );
        }

        if (gender == null || gender.isBlank()) {
            throw new IllegalArgumentException(
                "Gender is required."
            );
        }

        if (phoneNumber == null ||
                !phoneNumber.matches("[0-9]{10}")) {
            throw new IllegalArgumentException(
                "Phone number must contain 10 digits."
            );
        }

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Phone: " + phoneNumber);
    }
}
