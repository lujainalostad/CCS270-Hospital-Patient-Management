
import java.util.Scanner;

public class Main {

    // Scanner to read user input
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        // Create the patient management system
        PatientManagement management = new PatientManagement();

        int choice;

        //  displaying the menu until the user exits
        do {
            System.out.println("\n===== HOSPITAL PATIENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Delete Patient");
            System.out.println("4. Display All Patients");
            System.out.println("5. Exit");

            choice = readInteger("Enter your choice: ");

            if (choice >= 1 && choice <= 4) {

                // Asking the user which data structure to use
                System.out.println("\nChoose Data Structure:");
                System.out.println("1. Binary Search Tree (BST)");
                System.out.println("2. Hash Table");

                int structureChoice = readInteger("Enter your choice: ");

                if (structureChoice != 1 && structureChoice != 2) {
                    System.out.println("Invalid data structure choice.");
                    continue;
                }

                switch (choice) {

                    case 1:
                        addPatient(management, structureChoice);
                        break;

                    case 2:
                        searchPatient(management, structureChoice);
                        break;

                    case 3:
                        deletePatient(management, structureChoice);
                        break;

                    case 4:
                        management.displayPatients(structureChoice);
                        break;
                }

            } else if (choice == 5) {
                System.out.println("Exiting the system. Goodbye!");

            } else {
                System.out.println("Invalid menu choice. Try again.");
            }

        } while (choice != 5);

        input.close();
    }

    // Add a new patient
    private static void addPatient(PatientManagement management,
                                   int structureChoice) {

        System.out.println("\n--- Add New Patient ---");

        int id = readInteger("Enter Patient ID: ");

        System.out.print("Enter Patient Name: ");
        String name = input.nextLine();

        int age = readInteger("Enter Patient Age: ");

        System.out.print("Enter Gender: ");
        String gender = input.nextLine();

        System.out.print("Enter Diagnosis: ");
        String diagnosis = input.nextLine();

        System.out.print("Enter Contact Number: ");
        String contact = input.nextLine();

        try {
            Patient patient = new Patient(
                    id, name, age, gender, diagnosis, contact
            );

            boolean added = management.addPatient(patient, structureChoice);

            if (added) {
                System.out.println("Patient added successfully.");
            } else {
                System.out.println("Patient ID already exists.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Search for a patient
    private static void searchPatient(PatientManagement management,
                                      int structureChoice) {

        System.out.println("\n--- Search Patient ---");

        int id = readInteger("Enter Patient ID: ");

        Patient patient = management.searchPatient(id, structureChoice);

        if (patient != null) {
            System.out.println("\nPatient Found:");
            System.out.println(patient);
        } else {
            System.out.println("Patient not found.");
        }
    }

    // Delete a patient
    private static void deletePatient(PatientManagement management,
                                      int structureChoice) {

        System.out.println("\n--- Delete Patient ---");

        int id = readInteger("Enter Patient ID: ");

        boolean deleted = management.deletePatient(id, structureChoice);

        if (deleted) {
            System.out.println("Patient deleted successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }

    // Read an integer and handle invalid input
    private static int readInteger(String message) {

        while (true) {
            System.out.print(message);

            String value = input.nextLine();

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
