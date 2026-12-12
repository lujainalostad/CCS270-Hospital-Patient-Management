import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class Benchmark {

    public static void main(String[] args) {
        Patient[] patients = PatientGenerator.generatePatients(5_000);
        Collections.shuffle(Arrays.asList(patients), new Random(42));

        System.out.println("Prepared " + patients.length + " patients for benchmarking.");

        PatientBST bst = new PatientBST();

        long start = System.nanoTime();

        for (Patient patient : patients) {
            bst.insert(patient);
        }

        long elapsed = System.nanoTime() - start;
        System.out.printf("BST insert: %.3f ms%n", elapsed / 1_000_000.0);


        PatientHashTable hashTable = new PatientHashTable();

        long hashStart = System.nanoTime();

        for (Patient patient : patients) {
            hashTable.insert(patient);
        }

        long hashElapsed = System.nanoTime() - hashStart;
        System.out.printf("Hash Table insert: %.3f ms%n", hashElapsed / 1_000_000.0);


        int bstFound = 0;
        long bstSearchStart = System.nanoTime();

        for (Patient patient : patients) {
            if (bst.search(patient.getPatientID()) != null) {
                bstFound++;
            }
        }

        long bstSearchElapsed = System.nanoTime() - bstSearchStart;
        System.out.printf("BST search: %.3f ms (found %d of %d)%n",
                bstSearchElapsed / 1_000_000.0, bstFound, patients.length);


        int hashFound = 0;
        long hashSearchStart = System.nanoTime();

        for (Patient patient : patients) {
            if (hashTable.search(patient.getPatientID()) != null) {
                hashFound++;
            }
        }

        long hashSearchElapsed = System.nanoTime() - hashSearchStart;
        System.out.printf("Hash Table search: %.3f ms (found %d of %d)%n",
                hashSearchElapsed / 1_000_000.0, hashFound, patients.length);


        int bstDeleted = 0;
        long bstDeleteStart = System.nanoTime();

        for (Patient patient : patients) {
            if (bst.delete(patient.getPatientID())) {
                bstDeleted++;
            }
        }

        long bstDeleteElapsed = System.nanoTime() - bstDeleteStart;

        int hashDeleted = 0;
        long hashDeleteStart = System.nanoTime();

        for (Patient patient : patients) {
            if (hashTable.delete(patient.getPatientID())) {
                hashDeleted++;
            }
        }

        long hashDeleteElapsed = System.nanoTime() - hashDeleteStart;

        System.out.printf("BST delete: %.3f ms (deleted %d of %d)%n",
                bstDeleteElapsed / 1_000_000.0, bstDeleted, patients.length);
        System.out.printf("Hash Table delete: %.3f ms (deleted %d of %d)%n",
                hashDeleteElapsed / 1_000_000.0, hashDeleted, patients.length);
    }
}