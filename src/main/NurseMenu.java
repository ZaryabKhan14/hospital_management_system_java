package main;

import filehandling.FileManager;

import java.util.List;
import java.util.ArrayList;

public class NurseMenu {

    private static final String FILE = "data/nurses.csv";

    public static void show() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Nurse Management ---");
            System.out.println("1. Add Nurse");
            System.out.println("2. View All Nurses");
            System.out.println("3. Update Nurse");
            System.out.println("4. Delete Nurse");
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
        System.out.println("\n-- Add Nurse --");
        String id = ConsoleHelper.getInput("Nurse ID");
        String name = ConsoleHelper.getInput("Name");
        int age = ConsoleHelper.getIntInput("Age");
        String gender = ConsoleHelper.getInput("Gender");
        String phone = ConsoleHelper.getInput("Phone");
        String ward = ConsoleHelper.getInput("Assigned Ward ID");
        String shift = ConsoleHelper.getInput("Shift (Morning/Evening/Night)");

        if (id.isEmpty() || name.isEmpty()) {
            System.out.println("ID and Name are required.");
           
            return;
        }

        if (FileManager.recordExists(FILE, id)) {
            System.out.println("Nurse ID already exists.");
           
            return;
        }

        // Format: id,name,age,gender,phone,assignedWard,shift
        String record = id + "," + name + "," + age + "," + gender + ","
                + phone + "," + ward + "," + shift;
        FileManager.saveRecord(FILE, record);
        System.out.println("Nurse added successfully.");
       
    }

    public static void viewAll() {
        System.out.println("\n-- All Nurses --");
        List<String> records = FileManager.loadRecords(FILE);
        if (records.isEmpty()) {
            System.out.println("No nurses found.");
        } else {
            System.out.println("-----------------------------");
;
            for (String r : records) {
                String[] p = r.split(",");
                System.out.println("ID    : " + p[0]);
                System.out.println("Name  : " + p[1]);
                System.out.println("Ward  : " + p[5]);
                System.out.println("Shift : " + p[6]);
                System.out.println("-----------------------------");
;
            }
        }
       
    }

    public static void update() {
        System.out.println("\n-- Update Nurse --");
        String id = ConsoleHelper.getInput("Enter Nurse ID to update");
        if (!FileManager.recordExists(FILE, id)) {
            System.out.println("Nurse not found.");
           
            return;
        }
        String ward = ConsoleHelper.getInput("New Ward ID");
        String shift = ConsoleHelper.getInput("New Shift");

        List<String> records = FileManager.loadRecords(FILE);
        List<String> updated = new ArrayList<>();
        for (String r : records) {
            String[] p = r.split(",");
            if (p[0].trim().equals(id)) {
                p[5] = ward.isEmpty() ? p[5] : ward;
                p[6] = shift.isEmpty() ? p[6] : shift;
                updated.add(String.join(",", p));
            } else {
                updated.add(r);
            }
        }
        FileManager.rewriteFile(FILE, updated);
        System.out.println("Nurse updated successfully.");
       
    }

    public static void delete() {
        System.out.println("\n-- Delete Nurse --");
        String id = ConsoleHelper.getInput("Enter Nurse ID to delete");
        if (!FileManager.recordExists(FILE, id)) {
            System.out.println("Nurse not found.");
           
            return;
        }
        FileManager.deleteRecord(FILE, id);
        System.out.println("Nurse deleted successfully.");
       
    }
}