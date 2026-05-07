package org.example;

import java.util.Scanner;
import static org.example.SchoolServiceAPI.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("========================================");
        System.out.println("   SCHOOL MANAGEMENT SYSTEM (JSON)      ");
        System.out.println("========================================");

        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. View All Students");
            System.out.println("2. Add New Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        displayAll();
                        break;

                    case "2":
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Password: ");
                        String pass = scanner.nextLine();

                        // Address Details
                        System.out.print("Enter Country: ");
                        String country = scanner.nextLine();
                        System.out.print("Enter City: ");
                        String city = scanner.nextLine();
                        System.out.print("Enter Street Number: ");
                        String street = scanner.nextLine();

                        addStudent(new Student(name, age, pass, new Adress(country, city, street)));
                        break;

                    case "3":
                        System.out.print("Enter name of student to update: ");
                        String oldName = scanner.nextLine();
                        System.out.print("Enter NEW Name: ");
                        String newName = scanner.nextLine();
                        System.out.print("Enter NEW Age: ");
                        int newAge = Integer.parseInt(scanner.nextLine());

                        updateStudent(oldName, new Student(newName, newAge));
                        break;

                    case "4":
                        System.out.print("Enter name to delete: ");
                        String deleteName = scanner.nextLine();
                        deleteStudent(deleteName);
                        break;

                    case "5":
                        System.out.println("Exiting... Goodbye!");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number for age.");
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
        scanner.close();
    }
}