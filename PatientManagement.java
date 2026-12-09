
public class PatientManagement {

    // Creating the Binary Search Tree
    private PatientBST bst;

    // Creating the Hash Table
    private PatientHashTable hashTable;

    // Constructor
    public PatientManagement() {
        bst = new PatientBST();
        hashTable = new PatientHashTable();
    }

    // Insert a patient into the selected data structure
    public boolean addPatient(Patient patient, int choice) {

        if (choice == 1) {
            return bst.insert(patient);
        }
        else if (choice == 2) {
            return hashTable.insert(patient);
        }

        return false;
    }

    // Search for a patient using the selected data structure
    public Patient searchPatient(int patientID, int choice) {

        if (choice == 1) {
            return bst.search(patientID);
        }
        else if (choice == 2) {
            return hashTable.search(patientID);
        }

        return null;
    }

    // Delete a patient using the selected data structure
    public boolean deletePatient(int patientID, int choice) {

        if (choice == 1) {
            return bst.delete(patientID);
        }
        else if (choice == 2) {
            return hashTable.delete(patientID);
        }

        return false;
    }

    // Display all patients from the selected data structure
    public void displayPatients(int choice) {

        if (choice == 1) {
            bst.displayAll();
        }
        else if (choice == 2) {
            hashTable.displayAll();
        }
        else {
            System.out.println("Invalid data structure choice.");
        }
    }
}

