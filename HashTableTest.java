/** Independent correctness tests using fictional records. */
public class HashTableTest {
    private static int passed = 0;

    private static void check(String name, boolean result) {
        if (!result) {
            throw new AssertionError("FAIL: " + name);
        }
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        boolean rejected = false;
        try {
            new PatientHashTable(0);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check("Invalid capacity rejected", rejected);
        PatientHashTable ht = new PatientHashTable(5);
        Patient a = new Patient(101, "Test A", 21, "Test", "Fictional", "00000000");
        Patient b = new Patient(106, "Test B", 30, "Test", "Fictional", "00000000");
        Patient c = new Patient(111, "Test C", 42, "Test", "Fictional", "00000000");
        Patient d = new Patient(116, "Test D", 55, "Test", "Fictional", "00000000");
        Patient e = new Patient(102, "Test E", 20, "Test", "Fictional", "00000000");
        check("Empty search", ht.search(101) == null);
        check("Empty delete", !ht.delete(101));
        check("Null insertion rejected", !ht.insert(null));
        check("Insert patient", ht.insert(a));
        check("Search returns original record", ht.search(101) == a);
        check("Duplicate ID rejected", !ht.insert(new Patient(101, "Duplicate", 25, "Test", "Fictional", "00000000")) && ht.search(101) == a && ht.size() == 1);
        check("Colliding IDs inserted", ht.insert(b) && ht.insert(c) && ht.insert(d));
        check("Different bucket inserted", ht.insert(e));
        check("All colliding records accessible", ht.search(101) == a && ht.search(106) == b && ht.search(111) == c && ht.search(116) == d);
        check("Missing ID in occupied bucket", ht.search(121) == null);
        check("Size and load factor", ht.size() == 5 && ht.loadFactor() == 1.0);
        check("Delete middle node", ht.delete(111) && ht.search(111) == null && ht.search(116) == d && ht.search(106) == b && ht.search(101) == a);
        check("Delete tail node", ht.delete(101) && ht.search(101) == null && ht.search(106) == b);
        check("Delete head node", ht.delete(116) && ht.search(116) == null && ht.search(106) == b);
        check("Delete sole node in bucket", ht.delete(106) && ht.search(106) == null && ht.search(102) == e);
        check("Repeated delete rejected", !ht.delete(106));
        check("Reinsert deleted ID", ht.insert(b) && ht.search(106) == b);
        check("Negative lookup and deletion return not found", ht.search(-1) == null && !ht.delete(-1));
        boolean invalidId = false;
        try {
            new Patient(0, "Invalid", 20, "Test", "Fictional", "00000000");
        } catch (IllegalArgumentException ex) {
            invalidId = true;
        }
        check("Shared Patient rejects nonpositive ID", invalidId);
        check("Final size correct", ht.size() == 2);
        PatientHashTable oneBucket = new PatientHashTable(1);
        check("Capacity one handles chains", oneBucket.insert(a) && oneBucket.insert(b) && oneBucket.search(101) == a && oneBucket.search(106) == b);
        PatientHashTable defaults = new PatientHashTable();
        check("Default constructor", defaults.capacity() == 101 && defaults.insert(a));
        PatientManagement system = new PatientManagement();
        check("Management adds to both structures", system.addPatient(a, 1) && system.addPatient(a, 2));
        check("Management searches both structures", system.searchPatient(101, 1) == a && system.searchPatient(101, 2) == a);
        check("Management rejects duplicates in both", !system.addPatient(a, 1) && !system.addPatient(a, 2));
        check("Management stores structures independently", system.addPatient(b, 2) && system.searchPatient(106, 1) == null);
        java.io.PrintStream original = System.out;
        java.io.ByteArrayOutputStream buffer = new java.io.ByteArrayOutputStream();
        try {
            System.setOut(new java.io.PrintStream(buffer));
            system.displayPatients(2);
        } finally {
            System.setOut(original);
        }
        check("Management displays hash records", buffer.toString().contains("Patient ID: 101") && buffer.toString().contains("Patient ID: 106"));
        check("Management deletes from both", system.deletePatient(101, 1) && system.deletePatient(101, 2) && system.searchPatient(101, 1) == null && system.searchPatient(101, 2) == null);
        buffer.reset();
        try {
            System.setOut(new java.io.PrintStream(buffer));
            new PatientHashTable().displayAll();
        } finally {
            System.setOut(original);
        }
        check("Empty display", buffer.toString().contains("No patients found."));
        System.out.println("All " + passed + " checks passed.");
    }
}
