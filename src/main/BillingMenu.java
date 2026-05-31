package main;

import filehandling.FileManager;

import java.util.List;
import java.util.ArrayList;

public class BillingMenu {

    private static final String FILE = "data/bills.csv";

    public static void show() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Billing Management ---");
            System.out.println("1. Generate Bill");
            System.out.println("2. View All Bills");
            System.out.println("3. Mark Bill as Paid");
            System.out.println("4. Delete Bill");
            System.out.println("0. Back");
            System.out.println("-----------------------------");

            int choice = ConsoleHelper.getMenuChoice(0, 4);
            switch (choice) {
                case 1:
                    generate();
                    break;
                case 2:
                    viewAll();
                    break;
                case 3:
                    markPaid();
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

    public static void generate() {
        System.out.println("\n-- Generate Bill --");
        String id = ConsoleHelper.getInput("Bill ID");
        String patientId = ConsoleHelper.getInput("Patient ID");
        double consult = ConsoleHelper.getDoubleInput("Consultation Fee");
        double medicine = ConsoleHelper.getDoubleInput("Medicine Charges");
        double room = ConsoleHelper.getDoubleInput("Room Charges");
        double discount = ConsoleHelper.getDoubleInput("Discount (%)");

        if (id.isEmpty() || patientId.isEmpty()) {
            System.out.println("Bill ID and Patient ID are required.");
            System.out.print("\nPress Enter to continue...");
            return;
        }

        if (FileManager.recordExists(FILE, id)) {
            System.out.println("Bill ID already exists.");
            System.out.print("\nPress Enter to continue...");
            return;
        }

        double subtotal = consult + medicine + room;
        double total = subtotal - (subtotal * discount / 100);

        // Format: billId,patientId,consultFee,medicineFee,roomFee,discount,total,isPaid
        String record = id + "," + patientId + "," + consult + "," + medicine + ","
                + room + "," + discount + "," + total + ",false";
        FileManager.saveRecord(FILE, record);
        System.out.println("Bill generated. Total: Rs. " + total);
        System.out.print("\nPress Enter to continue...");
    }

    public static void viewAll() {
        System.out.println("\n-- All Bills --");
        List<String> records = FileManager.loadRecords(FILE);
        if (records.isEmpty()) {
            System.out.println("No bills found.");
        } else {
            System.out.println("-----------------------------");
            for (String r : records) {
                String[] p = r.split(",");
                System.out.println("Bill ID    : " + p[0]);
                System.out.println("Patient ID : " + p[1]);
                System.out.println("Total      : Rs. " + p[6]);
                System.out.println("Status     : " + (p[7].equals("true") ? "Paid" : "Unpaid"));
                System.out.println("-----------------------------");
            }
        }
        System.out.print("\nPress Enter to continue...");
    }

    public static void viewBill() {
        System.out.println("\n-- View My Bill --");
        String patientId = ConsoleHelper.getInput("Enter your Patient ID");
        List<String> records = FileManager.loadRecords(FILE);
        boolean found = false;
        for (String r : records) {
            String[] p = r.split(",");
            if (p[1].trim().equals(patientId)) {
                System.out.println("-----------------------------");
;
                System.out.println("Bill ID          : " + p[0]);
                System.out.println("Consultation Fee : Rs. " + p[2]);
                System.out.println("Medicine Charges : Rs. " + p[3]);
                System.out.println("Room Charges     : Rs. " + p[4]);
                System.out.println("Discount         : " + p[5] + "%");
                System.out.println("Total Amount     : Rs. " + p[6]);
                System.out.println("Status           : " + (p[7].equals("true") ? "Paid" : "Unpaid"));
                System.out.println("-----------------------------");
;
                found = true;
            }
        }
        if (!found) System.out.println("No bill found for this patient.");
       
    }

    public static void markPaid() {
        System.out.println("\n-- Mark Bill as Paid --");
        String id = ConsoleHelper.getInput("Enter Bill ID");

        if (!FileManager.recordExists(FILE, id)) {
            System.out.println("Bill not found.");

            return;
        }

        List<String> records = FileManager.loadRecords(FILE);
        List<String> updated = new ArrayList<>();
        for (String r : records) {
            String[] p = r.split(",");
            if (p[0].trim().equals(id)) {
                p[7] = "true";
                updated.add(String.join(",", p));
            } else {
                updated.add(r);
            }
        }
        FileManager.rewriteFile(FILE, updated);
        System.out.println("Bill marked as paid.");
       
    }

    public static void delete() {
        System.out.println("\n-- Delete Bill --");
        String id = ConsoleHelper.getInput("Enter Bill ID to delete");
        if (!FileManager.recordExists(FILE, id)) {
            System.out.println("Bill not found.");

            return;
        }
        FileManager.deleteRecord(FILE, id);
        System.out.println("Bill deleted.");
       
    }
}