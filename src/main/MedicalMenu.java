package main;

import filehandling.FileManager;

import java.util.ArrayList;
import java.util.List;

public class MedicalMenu {

    private static final String DIAGNOSIS_FILE = "data/diagnoses.csv";
    private static final String PRESCRIPTION_FILE = "data/prescriptions.csv";

    public static void addDiagnosis(String doctor_id) {
        System.out.println("\n-- Add Diagnosis --");
        String id = ConsoleHelper.getInput("Diagnosis ID");
//        String patientId = ConsoleHelper.getInput("Patient ID");
        String patient_id =  select_patient_credentials();

        if (patient_id == null){
            System.out.println("Doctor not logged in.");
            return;
        }
        System.out.println("Patient id: " + patient_id);


        if (doctor_id == null){
            System.out.println("Doctor not logged in.");
            return;
        }
        //        String doctorId = ConsoleHelper.getInput("Doctor ID");
        System.out.println("Doctor ID: " + doctor_id);
        String date = ConsoleHelper.getInput("Date");
        String description = ConsoleHelper.getInput("Description");

        if (id.isEmpty() || patient_id.isEmpty() || description.isEmpty()) {
            System.out.println("ID, Patient ID and Description are required.");
            


            return;
        }

        String record = id + "," + patient_id + "," + doctor_id + "," + date + "," + description;
        FileManager.saveRecord(DIAGNOSIS_FILE, record);
        System.out.println("Diagnosis added successfully.");
        


    }

    public static void addPrescription(String doctor_id) {
        System.out.println("\n-- Add Prescription --");
        String id = ConsoleHelper.getInput("Prescription ID");

//        String patientId = ConsoleHelper.getInput("Patient ID");
        String patient_id =  select_patient_credentials();

        if (patient_id == null){
            System.out.println("Doctor not logged in.");
            return;
        }
        System.out.println("Patient id: " + patient_id);
//        String doctorId = ConsoleHelper.getInput("Doctor ID");
        System.out.println("Doctor ID: " + doctor_id);

        String medicine = ConsoleHelper.getInput("Medicine Name");
        String dosage = ConsoleHelper.getInput("Dosage");
        String date = ConsoleHelper.getInput("Date");

        if (id.isEmpty() || patient_id.isEmpty() || medicine.isEmpty()) {
            System.out.println("ID, Patient ID and Medicine are required.");
            


            return;
        }

        String record = id + "," + patient_id + "," + doctor_id + "," + medicine + "," + dosage + "," + date;
        FileManager.saveRecord(PRESCRIPTION_FILE, record);
        System.out.println("Prescription added successfully.");
        


    }

    public static void viewRecords(String patient_id) {
        System.out.println("\n-- View Medical Records --");
//        String patientId = ConsoleHelper.getInput("Enter Patient ID");

        System.out.println("Patient ID: " + patient_id);
        // Show diagnoses
        System.out.println("\nDiagnoses:");
        System.out.println("-----------------------------");
;
        List<String> diagnoses = FileManager.loadRecords(DIAGNOSIS_FILE);
        boolean found = false;
        for (String r : diagnoses) {
            String[] p = r.split(",", -1);
            if (p[1].trim().equals(patient_id)) {
                System.out.println("ID          : " + p[0]);
                System.out.println("Doctor      : " + p[2]);
                System.out.println("Date        : " + p[3]);
                System.out.println("Description : " + p[4]);
                System.out.println("-----------------------------");
;
                found = true;
            }
        }
        if (!found) System.out.println("No diagnoses found.");

        System.out.println("\nPrescriptions:");
        System.out.println("-----------------------------");
;
        List<String> prescriptions = FileManager.loadRecords(PRESCRIPTION_FILE);
        found = false;
        for (String r : prescriptions) {
            String[] p = r.split(",", -1);
            if (p[1].trim().equals(patient_id)) {
                System.out.println("ID       : " + p[0]);
                System.out.println("Doctor   : " + p[2]);
                System.out.println("Medicine : " + p[3]);
                System.out.println("Dosage   : " + p[4]);
                System.out.println("Date     : " + p[5]);
                System.out.println("-----------------------------");
;
                found = true;
            }
        }
        if (!found) System.out.println("No prescriptions found.");
        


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