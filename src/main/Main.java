package main;

import auth.LoginManager;
import filehandling.FileManager;

public class Main {

    // ── File paths ───────────────────────────────────────────
    static final String PATIENTS_FILE = "data/patients.csv";
    static final String DOCTORS_FILE = "data/doctors.csv";
    static final String NURSES_FILE = "data/nurses.csv";
    static final String APPOINTMENTS_FILE = "data/appointments.csv";
    static final String WARDS_FILE = "data/wards.csv";
    static final String BEDS_FILE = "data/beds.csv";
    static final String BILLS_FILE = "data/bills.csv";
    static final String CREDENTIALS_FILE = "data/credentials.csv";

    public static void main(String[] args) {

        // Make sure all files exist on startup
        FileManager.createFileIfNotExists(PATIENTS_FILE);
        FileManager.createFileIfNotExists(DOCTORS_FILE);
        FileManager.createFileIfNotExists(NURSES_FILE);
        FileManager.createFileIfNotExists(APPOINTMENTS_FILE);
        FileManager.createFileIfNotExists(WARDS_FILE);
        FileManager.createFileIfNotExists(BEDS_FILE);
        FileManager.createFileIfNotExists(BILLS_FILE);
        FileManager.createFileIfNotExists(CREDENTIALS_FILE);

        System.out.println("=============================");
        System.out.println(" Hospital Management System ");
        System.out.println("=============================");

        boolean running = true;
        while (running) {
            String[] session = LoginManager.login();
            if (session == null) {
                System.out.println("\n1. Try Again");
                System.out.println("0. Exit");
                int c = ConsoleHelper.getMenuChoice(0, 1);
                if (c == 0) running = false;
                continue;
            }

            String role = session[2];
            boolean loggedIn = true;

            while (loggedIn) {
                switch (role) {
                    case "Admin":
                        loggedIn = adminMenu();
                        break;
                    case "Doctor":
                        loggedIn = doctorMenu(session[0]);
                        break;
                    case "Patient":
                        loggedIn = patientMenu(session[0]);
                        break;
                    default:
                        System.out.println("Unknown role.");
                        loggedIn = false;
                }
            }
        }

        System.out.println("\nThank you. Goodbye!");
    }

    // ── Admin Menu ───────────────────────────────────────────
    static boolean adminMenu() {
        System.out.println("\n--- Admin Menu ---");
        System.out.println("1. Manage Patients");
        System.out.println("2. Manage Doctors");
        System.out.println("3. Manage Nurses");
        System.out.println("4. Manage Wards & Beds");
        System.out.println("5. Manage Appointments");
        System.out.println("6. Manage Billing");
        System.out.println("0. Logout");
        System.out.println("-----------------------------");

        int choice = ConsoleHelper.getMenuChoice(0, 6);
        switch (choice) {
            case 1:
                PatientMenu.show();
                break;
            case 2:
                DoctorMenu.show();
                break;
            case 3:
                NurseMenu.show();
                break;
            case 4:
                WardMenu.show();
                break;
            case 5:
                AppointmentMenu.show();
                break;
            case 6:
                BillingMenu.show();
                break;
            case 0:
                return false;
        }
        return true;
    }

    // ── Doctor Menu ──────────────────────────────────────────
    static boolean doctorMenu(String doctor_id) {
        System.out.println("\n--- Doctor Menu ---");
        System.out.println("1. View My Appointments");
        System.out.println("2. View Assigned Patients");
        System.out.println("3. Add Diagnosis");
        System.out.println("4. Add Prescription");
        System.out.println("0. Logout");
        System.out.println("-----------------------------");

        int choice = ConsoleHelper.getMenuChoice(0, 4);
        switch (choice) {
            case 1:
                AppointmentMenu.viewAll();
                break;
            case 2:
                PatientMenu.viewAll();
                break;
            case 3:
                MedicalMenu.addDiagnosis(doctor_id);
                break;
            case 4:
                MedicalMenu.addPrescription(doctor_id);
                break;
            case 0:
                return false;
        }
        return true;
    }

    // ── Patient Menu ─────────────────────────────────────────
    static boolean patientMenu(String patient_id) {
        System.out.println("\n--- Patient Menu ---");
        System.out.println("1. View My Appointments");
        System.out.println("2. Book Appointment");
        System.out.println("3. Cancel Appointment");
        System.out.println("4. View Medical Records");
        System.out.println("5. View My Bill");
        System.out.println("0. Logout");
        System.out.println("-----------------------------");

        int choice = ConsoleHelper.getMenuChoice(0, 5);
        switch (choice) {
            case 1:
                AppointmentMenu.viewAll();
                break;
            case 2:
                AppointmentMenu.book(patient_id);
                break;
            case 3:
                AppointmentMenu.cancel();
                break;
            case 4:
                MedicalMenu.viewRecords(patient_id);
                break;
            case 5:
                BillingMenu.viewBill();
                break;
            case 0:
                return false;
        }
        return true;
    }
}