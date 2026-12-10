/**
 * Hash table with separate chaining using custom singly linked nodes.
 */
public class PatientHashTable {
    private static class Node {
        Patient patient;
        Node next;

        Node(Patient patient, Node next) {
            this.patient = patient;
            this.next = next;
        }
    }

    private final Node[] table;
    private int count;

    // Default capacity used by PatientManagement.
    public PatientHashTable() {
        this(101);
    }

    public PatientHashTable(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        table = new Node[capacity];
        count = 0;
    }

    // Converts a patient ID into a valid bucket index.
    private int hash(int id) {
        return Math.floorMod(id, table.length);
    }

    // Returns false for null patients or duplicate IDs.
    public boolean insert(Patient patient) {
        if (patient == null) {
            return false;
        }
        int id = patient.getPatientID();
        if (search(id) != null) {
            return false;
        }
        int index = hash(id);
        // Insert at the front of the linked list in this bucket.
        table[index] = new Node(patient, table[index]);
        count++;
        return true;
    }

    // Returns the matching patient, or null if the ID is not found.
    public Patient search(int id) {
        int index = hash(id);
        Node current = table[index];
        while (current != null) {
            if (current.patient.getPatientID() == id) {
                return current.patient;
            }
            current = current.next;
        }
        return null;
    }

    // Removes the matching node without losing the remaining chain.
    public boolean delete(int id) {
        int index = hash(id);
        Node current = table[index];
        Node previous = null;
        while (current != null) {
            if (current.patient.getPatientID() == id) {
                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                count--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    // Displays patients in bucket order, not sorted by ID.
    public void displayAll() {
        if (count == 0) {
            System.out.println("No patients found.");
            return;
        }
        for (int i = 0; i < table.length; i++) {
            Node current = table[i];
            while (current != null) {
                System.out.println(current.patient);
                System.out.println("--------------------");
                current = current.next;
            }
        }
    }

    public int size() {
        return count;
    }

    public int capacity() {
        return table.length;
    }

    public double loadFactor() {
        return (double) count / table.length;
    }
}
