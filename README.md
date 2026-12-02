# Hospital Patient & Appointment Scheduler

## Project Overview
A Java-based console application to manage hospital patients, doctors, and appointments. It supports appointment booking, rescheduling, cancellation, and persistent file storage.

## Features
- Register and view patients
- View doctors by medical specialization
- Search doctors by specialization
- Book appointments
- Reschedule appointments
- Cancel appointments
- Prevent double booking for the same doctor at the same date and time
- Validate appointment dates to prevent past bookings
- Store patient, doctor, and appointment records in CSV files
- Preserve appointment data after application restart

## Technologies Used
- Java 11+
- Java Collections (Map, List)
- Java Date and Time API (`LocalDateTime`)
- Java NIO.2 File API
- VS Code

## Project Structure
```text
HospitalAppointmentScheduler/
├── data/
│   ├── patients.csv
│   ├── doctors.csv
│   └── appointments.csv
├── src/
│   ├── model/
│   ├── repository/
│   ├── service/
│   └── ui/
├── screenshots/
└── README.md
```

## How to Run

Compile the project using PowerShell:

```powershell
javac -d out src\model\*.java src\repository\*.java src\service\*.java src\ui\*.java
```

Run the application:

```powershell
java -cp out ui.Main
```

## Sample Test Results
- Doctor directory displayed successfully.
- Appointment booking completed successfully.
- Duplicate appointment for the same doctor and time was rejected.
- Appointment rescheduling completed successfully.
- Appointment cancellation completed successfully.
- Appointment records persisted after restarting the application.

## Sample Data
Sample patient, doctor, and appointment records are stored in the `data` folder.

## Author
CodeNova Java Internship – Batch 02
---

## Project Screenshots

### 1. Patient Registration
![Patient Registration](screenshots/01_Add_Patient.png)

### 2. Doctor Appointment
![Doctor Appointment](screenshots/02_Doctor_Appointment.png)

### 3. Appointment Rescheduling and Cancellation
![Appointment Rescheduling](screenshots/03_Reschedule_Cancel.png)

### 4. Data Persistence After Restart
![Data Persistence](screenshots/04_Data_Persistence.png)