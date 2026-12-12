public class CorrectnessTest {

    public static void main(String[] args) {
        Patient[] patients = PatientGenerator.generatePatients(3);

        if (patients.length != 3
                || patients[0].getPatientID() != 1
                || patients[1].getPatientID() != 2
                || patients[2].getPatientID() != 3) {
            throw new AssertionError("Unexpected patient count or IDs");
        }

        System.out.println("PASS: Generated patients 1, 2, and 3");

        PatientBST bst = new PatientBST();
        PatientHashTable hashTable = new PatientHashTable();

        if (bst.search(1) != null || hashTable.search(1) != null) {
            throw new AssertionError("Search should return null when empty");
        }

        System.out.println("PASS: Both structures returned null when empty");

        if (bst.delete(1) || hashTable.delete(1)) {
            throw new AssertionError("Delete should return false when empty");
        }

        System.out.println("PASS: Both structures rejected deletion when empty");

        if (bst.insert(null) || hashTable.insert(null)) {
            throw new AssertionError("Insert should reject a null patient");
        }

        System.out.println("PASS: Both structures rejected null insertion");

        for (Patient patient : patients) {
            int id = patient.getPatientID();

            if (!bst.insert(patient)) {
                throw new AssertionError("BST insert failed for ID " + id);
            }

            if (!hashTable.insert(patient)) {
                throw new AssertionError("Hash table insert failed for ID " + id);
            }
        }

        System.out.println("PASS: Inserted all three patients into both structures");

        for (Patient patient : patients) {
            int id = patient.getPatientID();

            if (bst.search(id) != patient) {
                throw new AssertionError("BST search returned the wrong record for ID " + id);
            }

            if (hashTable.search(id) != patient) {
                throw new AssertionError("Hash table search returned the wrong record for ID " + id);
            }
        }

        System.out.println("PASS: Found all three patients in both structures");

        int deletedId = patients[1].getPatientID();

        if (!bst.delete(deletedId) || bst.search(deletedId) != null) {
            throw new AssertionError("BST could not remove patient " + deletedId);
        }

        if (!hashTable.delete(deletedId) || hashTable.search(deletedId) != null) {
            throw new AssertionError("Hash table could not remove patient " + deletedId);
        }

        System.out.println("PASS: Deleted patient 2 from both structures");

        Patient duplicate = PatientGenerator.createPatient(1);

        if (bst.insert(duplicate)) {
            throw new AssertionError("BST accepted duplicate ID 1");
        }

        if (hashTable.insert(duplicate)) {
            throw new AssertionError("Hash table accepted duplicate ID 1");
        }

        System.out.println("PASS: Both structures rejected duplicate ID 1");
    }
}