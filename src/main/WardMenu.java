package main;

import filehandling.FileManager;

import java.util.List;
import java.util.ArrayList;

public class WardMenu {

    private static final String WARDS_FILE = "data/wards.csv";
    private static final String BEDS_FILE = "data/beds.csv";
    private static final String PATIENTS_FILE = "data/patients.csv";

    public static void show() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Ward & Bed Management ---");
            System.out.println("1. Add Ward");
            System.out.println("2. View All Wards");
            System.out.println("3. View Beds in Ward");
            System.out.println("4. Assign Bed to Patient");
            System.out.println("5. Release Bed");
            System.out.println("0. Back");
            System.out.println("-----------------------------");
;

            int choice = ConsoleHelper.getMenuChoice(0, 5);
            switch (choice) {
                case 1:
                    addWard();
                    break;
                case 2:
                    viewWards();
                    break;
                case 3:
                    viewBeds();
                    break;
                case 4:
                    assignBed();
                    break;
                case 5:
                    releaseBed();
                    break;
                case 0:
                    running = false;
                    break;
            }
        }
    }

    static void addWard() {
        System.out.println("\n-- Add Ward --");
        String id = ConsoleHelper.getInput("Ward ID");
        String name = ConsoleHelper.getInput("Ward Name");
        int beds = ConsoleHelper.getIntInput("Total Beds");

        if (FileManager.recordExists(WARDS_FILE, id)) {
            System.out.println("Ward ID already exists.");
           
            return;
        }

        // Format: wardId,wardName,totalBeds,availableBeds
        FileManager.saveRecord(WARDS_FILE, id + "," + name + "," + beds + "," + beds);

        // Auto create beds
        for (int i = 1; i <= beds; i++) {
            String bedId = id + "-B" + String.format("%02d", i);
            // Format: bedId,wardId,isAvailable,assignedPatientId
            FileManager.saveRecord(BEDS_FILE, bedId + "," + id + ",true,");
        }

        System.out.println("Ward added with " + beds + " beds.");
       
    }

    static void viewWards() {
        System.out.println("\n-- All Wards --");
        List<String> records = FileManager.loadRecords(WARDS_FILE);
        if (records.isEmpty()) {
            System.out.println("No wards found.");
        } else {
            System.out.println("-----------------------------");
;
            for (String r : records) {
                String[] p = r.split(",");
                System.out.println("Ward ID        : " + p[0]);
                System.out.println("Ward Name      : " + p[1]);
                System.out.println("Total Beds     : " + p[2]);
                System.out.println("Available Beds : " + p[3]);
                System.out.println("-----------------------------");
;
            }
        }
       
    }

    static void viewBeds() {
        System.out.println("\n-- View Beds --");
        String wardId = ConsoleHelper.getInput("Enter Ward ID");
        List<String> records = FileManager.loadRecords(BEDS_FILE);
        System.out.println("-----------------------------");
;
        boolean found = false;
        for (String r : records) {
            String[] p = r.split(",");
            if (p[1].trim().equals(wardId)) {
                System.out.println("Bed ID    : " + p[0]);
                System.out.println("Status    : " + (p[2].equals("true") ? "Available" : "Occupied"));
                System.out.println("Patient   : " + (p[3].trim().isEmpty() ? "None" : p[3]));
                System.out.println("-----------------------------");
;
                found = true;
            }
        }
        if (!found) System.out.println("No beds found for this ward.");
       
    }

    static void assignBed() {
        System.out.println("\n-- Assign Bed --");
        String bedId = ConsoleHelper.getInput("Bed ID");
        String patientId = ConsoleHelper.getInput("Patient ID");

        // Update bed
        List<String> beds = FileManager.loadRecords(BEDS_FILE);
        List<String> newBeds = new ArrayList<>();
        String wardId = "";
        boolean bedFound = false;

        for (String r : beds) {
            String[] p = r.split(",", -1);
            if (p[0].trim().equals(bedId)) {
                if (p[2].equals("false")) {
                    System.out.println("Bed is already occupied.");
                   
                    return;
                }
                wardId = p[1].trim();
                p[2] = "false";
                p[3] = patientId;
                newBeds.add(String.join(",", p));
                bedFound = true;
            } else {
                newBeds.add(r);
            }
        }

        if (!bedFound) {
            System.out.println("Bed ID not found.");
           
            return;
        }

        List<String> wards = FileManager.loadRecords(WARDS_FILE);
        List<String> newWards = new ArrayList<>();
        for (String r : wards) {
            String[] p = r.split(",");
            if (p[0].trim().equals(wardId)) {
                int avail = Integer.parseInt(p[3].trim());
                p[3] = String.valueOf(avail > 0 ? avail - 1 : 0);
                newWards.add(String.join(",", p));
            } else {
                newWards.add(r);
            }
        }

        // Update patient admission
        List<String> patients = FileManager.loadRecords(PATIENTS_FILE);
        List<String> newPatients = new ArrayList<>();
        for (String r : patients) {
            String[] p = r.split(",", -1);
            if (p[0].trim().equals(patientId)) {
                p[7] = "true";
                p[8] = wardId;
                newPatients.add(String.join(",", p));
            } else {
                newPatients.add(r);
            }
        }

        FileManager.rewriteFile(BEDS_FILE, newBeds);
        FileManager.rewriteFile(WARDS_FILE, newWards);
        FileManager.rewriteFile(PATIENTS_FILE, newPatients);

        System.out.println("Bed assigned successfully.");
       
    }

    static void releaseBed() {
        System.out.println("\n-- Release Bed --");
        String bedId = ConsoleHelper.getInput("Bed ID to release");

        List<String> beds = FileManager.loadRecords(BEDS_FILE);
        List<String> newBeds = new ArrayList<>();
        String wardId = "", patientId = "";

        for (String r : beds) {
            String[] p = r.split(",", -1);
            if (p[0].trim().equals(bedId)) {
                wardId = p[1].trim();
                patientId = p[3].trim();
                p[2] = "true";
                p[3] = "";
                newBeds.add(String.join(",", p));
            } else {
                newBeds.add(r);
            }
        }

        List<String> wards = FileManager.loadRecords(WARDS_FILE);
        List<String> newWards = new ArrayList<>();
        for (String r : wards) {
            String[] p = r.split(",");
            if (p[0].trim().equals(wardId)) {
                int total = Integer.parseInt(p[2].trim());
                int avail = Integer.parseInt(p[3].trim());
                p[3] = String.valueOf(avail < total ? avail + 1 : total);
                newWards.add(String.join(",", p));
            } else {
                newWards.add(r);
            }
        }

        List<String> patients = FileManager.loadRecords(PATIENTS_FILE);
        List<String> newPatients = new ArrayList<>();
        for (String r : patients) {
            String[] p = r.split(",", -1);
            if (!patientId.isEmpty() && p[0].trim().equals(patientId)) {
                p[7] = "false";
                p[8] = "";
                newPatients.add(String.join(",", p));
            } else {
                newPatients.add(r);
            }
        }

        FileManager.rewriteFile(BEDS_FILE, newBeds);
        FileManager.rewriteFile(WARDS_FILE, newWards);
        FileManager.rewriteFile(PATIENTS_FILE, newPatients);

        System.out.println("Bed released successfully.");
       
    }
}