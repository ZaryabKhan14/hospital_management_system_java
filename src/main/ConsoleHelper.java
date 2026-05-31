package main;

import java.util.Scanner;

public class ConsoleHelper {

    private static Scanner sc = new Scanner(System.in);

    public static String getInput(String prompt) {
        System.out.print(prompt + ": ");
        return sc.nextLine().trim();
    }

    public static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + ": ");
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt + ": ");
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static int getMenuChoice(int min, int max) {
        while (true) {
            int choice = getIntInput("Enter choice");
            if (choice >= min && choice <= max) return choice;
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }


}