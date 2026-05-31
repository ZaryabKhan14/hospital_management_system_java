package main;

import filehandling.FileManager;

import java.util.List;
import java.util.ArrayList;

public class DoctorMenu {

    private static final String FILE = "data/doctors.csv";

    public static void show() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Doctor Management ---");
            System.out.println("1. Add Doctor");
            System.out.println("2. View All Doctors");
            System.out.println("3. Update Doctor");
            System.out.println("4. Delete Doctor");
            System.out.println("0. Back");
            System.out.println("-----------------------------");
;

            int choice = ConsoleHelper.getMenuChoice(0, 4);
            switch (choice) {
                case 1:
                    add();
                    break;
                case 2:
                    viewAll();
                    break;
                case 3:
                    update();
                    break;
                case 4:
                    delete();
                    break;
                case 0:
                    running = false;
                    break;
            }
        }
    }

    public static void add() {
        System.out.println("\n-- Add Doctor --");
        String id = ConsoleHelper.getInput("Doctor ID");
        String name = ConsoleHelper.getInput("Name");
        int age = ConsoleHelper.getIntInput("Age");
        String gender = ConsoleHelper.getInput("Gender");
        String phone = ConsoleHelper.getInput("Phone");
        String specialization = ConsoleHelper.getInput("Specialization");
        String qualification = ConsoleHelper.getInput("Qualification");
        double fee = ConsoleHelper.getDoubleInput("Consultation Fee");

        if (id.isEmpty() || name.isEmpty()) {
            System.out.println("ID and Name are required.");
            
            return;
        }

        if (FileManager.recordExists(FILE, id)) {
            System.out.println("Doctor ID already exists.");
            
            return;
        }

        // Format: id,name,age,gender,phone,specialization,qualification,consultationFee
        String record = id + "," + name + "," + age + "," + gender + "," + phone + ","
                + specialization + "," + qualification + "," + fee;
        FileManager.saveRecord(FILE, record);
        System.out.println("Doctor added successfully.");
        
    }

    public static void viewAll() {
        System.out.println("\n-- All Doctors --");
        List<String> records = FileManager.loadRecords(FILE);
        if (records.isEmpty()) {
            System.out.println("No doctors found.");
        } else {
            System.out.println("-----------------------------");
;
            for (String r : records) {
                String[] p = r.split(",");
                System.out.println("ID             : " + p[0]);
                System.out.println("Name           : " + p[1]);
                System.out.println("Specialization : " + p[5]);
                System.out.println("Qualification  : " + p[6]);
                System.out.println("Fee            : Rs. " + p[7]);
                System.out.println("-----------------------------");
;
            }
        }
        
    }

    public static void update() {
        System.out.println("\n-- Update Doctor --");
        String id = ConsoleHelper.getInput("Enter Doctor ID to update");
        if (!FileManager.recordExists(FILE, id)) {
            System.out.println("Doctor not found.");
            
            return;
        }

        String phone = ConsoleHelper.getInput("New Phone");
        String specialization = ConsoleHelper.getInput("New Specialization");
        double fee = ConsoleHelper.getDoubleInput("New Consultation Fee");

        List<String> records = FileManager.loadRecords(FILE);
        List<String> updated = new ArrayList<>();
        for (String r : records) {
            String[] p = r.split(",");
            if (p[0].trim().equals(id)) {
                p[4] = phone.isEmpty() ? p[4] : phone;
                p[5] = specialization.isEmpty() ? p[5] : specialization;
                p[7] = String.valueOf(fee);
                updated.add(String.join(",", p));
            } else {
                updated.add(r);
            }
        }
        FileManager.rewriteFile(FILE, updated);
        System.out.println("Doctor updated successfully.");
        
    }

    public static void delete() {
        System.out.println("\n-- Delete Doctor --");
        String id = ConsoleHelper.getInput("Enter Doctor ID to delete");
        if (!FileManager.recordExists(FILE, id)) {
            System.out.println("Doctor not found.");
            
            return;
        }
        FileManager.deleteRecord(FILE, id);
        System.out.println("Doctor deleted successfully.");
        
    }
}