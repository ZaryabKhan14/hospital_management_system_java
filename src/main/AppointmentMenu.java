package main;

import filehandling.FileManager;

import java.util.List;
import java.util.ArrayList;

public class AppointmentMenu {

    private static final String FILE = "data/appointments.csv";

    public static void show() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Appointment Management ---");
            System.out.println("1. Book Appointment");
            System.out.println("2. Cancel Appointment");
            System.out.println("3. View All Appointments");
            System.out.println("0. Back");
            System.out.println("-----------------------------");

            int choice = ConsoleHelper.getMenuChoice(0, 3);
            switch (choice) {
                case 1:
                    String patient_id =  select_patient_credentials();
                    if(patient_id != null){
                    book(patient_id);
                    }
                    break;
                case 2:
                    cancel();
                    break;
                case 3:
                    viewAll();
                    break;
                case 0:
                    running = false;
                    break;
            }
        }
    }

    public static void book(String patient_id) {
        System.out.println("\n-- Book Appointment --");
        String id = ConsoleHelper.getInput("Appointment ID");
//        String patientId = ConsoleHelper.getInput("Patient ID");
        System.out.println("Patient ID: " + patient_id);

        String doctor_id = select_doctor_credentials();
        if (doctor_id == null){
            System.out.println("Doctor DATA IS NOT valid.");
            return;
        }
//        String doctorId = ConsoleHelper.getInput("Doctor ID");
        System.out.println("Doctor ID: " + doctor_id);

        String date = ConsoleHelper.getInput("Date (e.g. 2026-05-10)");
        String timeSlot = ConsoleHelper.getInput("Time Slot (e.g. 10:00AM)");
        String notes = ConsoleHelper.getInput("Notes (optional)");

        if (id.isEmpty() || patient_id.isEmpty() || doctor_id.isEmpty() || date.isEmpty()) {
            System.out.println("ID, Patient ID, Doctor ID and Date are required.");
                        return;
        }

        if (FileManager.recordExists(FILE, id)) {
            System.out.println("Appointment ID already exists.");
                        return;
        }

        // Format: appointmentId,patientId,doctorId,date,timeSlot,status,notes
        String record = id + "," + patient_id + "," + doctor_id + ","
                + date + "," + timeSlot + ",Scheduled," + notes;
        FileManager.saveRecord(FILE, record);
        System.out.println("Appointment booked successfully.");
            }

    public static void cancel() {
        System.out.println("\n-- Cancel Appointment --");
        String id = ConsoleHelper.getInput("Appointment ID to cancel");

        if (!FileManager.recordExists(FILE, id)) {
            System.out.println("Appointment not found.");
                        return;
        }

        List<String> records = FileManager.loadRecords(FILE);
        List<String> updated = new ArrayList<>();
        for (String r : records) {
            String[] p = r.split(",", -1);
            if (p[0].trim().equals(id)) {
                p[5] = "Cancelled";
                updated.add(String.join(",", p));
            } else {
                updated.add(r);
            }
        }
        FileManager.rewriteFile(FILE, updated);
        System.out.println("Appointment cancelled.");
                }

    public static void viewAll() {
        System.out.println("\n-- All Appointments --");
        List<String> records = FileManager.loadRecords(FILE);
        if (records.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            System.out.println("-----------------------------");
            for (String r : records) {
                String[] p = r.split(",", -1);
                System.out.println("ID        : " + p[0]);
                System.out.println("Patient   : " + p[1]);
                System.out.println("Doctor    : " + p[2]);
                System.out.println("Date      : " + p[3]);
                System.out.println("Time      : " + p[4]);
                System.out.println("Status    : " + p[5]);
                System.out.println("-----------------------------");
            }
        }
            }



    public static String select_doctor_credentials() {

        List<String> records = FileManager.loadRecords("data/credentials.csv");
        List<String[]> doctors = new ArrayList<>();

        System.out.println("\n-- Select Doctor --");

        int i = 1;

        for (String records_doctor : records) {

            String[] doctor_records = records_doctor.split(",");

            if (doctor_records.length >= 4 && doctor_records[3].equalsIgnoreCase("Doctor")) {

                System.out.println(i + ". " + doctor_records[0] + " - " + doctor_records[1]);

                doctors.add(doctor_records);

                i++;
            }
        }

        if (doctors.isEmpty()) {
            System.out.println("No Doctor found.");
            return null;
        }

        int choice = ConsoleHelper.getMenuChoice(1, doctors.size());

        String[] selected = doctors.get(choice - 1);

        String confirm = ConsoleHelper.getInput("Confirm? (y/n)");

        if (!confirm.equalsIgnoreCase("y")) {
            return null;
        }

        return selected[0];
    }



    public static String select_patient_credentials() {

        List<String> records = FileManager.loadRecords("data/credentials.csv");
        List<String[]> patients = new ArrayList<>();

        System.out.println("\n-- Select Patient --");

        int i = 1;

        for (String records_patient : records) {

            String[] patient_records = records_patient.split(",");

            if (patient_records.length >= 4 && patient_records[3].equalsIgnoreCase("Patient")) {

                System.out.println(i + ". " + patient_records[0] + " - " + patient_records[1]);

                patients.add(patient_records);

                i++;
            }
        }

        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return null;
        }

        int choice = ConsoleHelper.getMenuChoice(1, patients.size());

        String[] selected = patients.get(choice - 1);

        String confirm = ConsoleHelper.getInput("Confirm? (y/n)");

        if (!confirm.equalsIgnoreCase("y")) {
            return null;
        }

        return selected[0];
    }
}