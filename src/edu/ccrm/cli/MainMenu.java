package edu.ccrm.cli;

import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n==== Campus Course & Records Manager ====");
            System.out.println("1. Manage Students");
            System.out.println("2. Manage Courses");
            System.out.println("3. Enrollments & Grades");
            System.out.println("4. Import/Export Data");
            System.out.println("5. Backup & Reports");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Student Management...");
                    break;
                case 2:
                    System.out.println("Course Management...");
                    break;
                case 3:
                    System.out.println("Enrollment & Grades...");
                    break;
                case 4:
                    System.out.println("File Operations...");
                    break;
                case 5:
                    System.out.println("Backup & Reports...");
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}
