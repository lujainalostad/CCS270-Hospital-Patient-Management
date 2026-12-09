
public class Patient {

    // Patient's unique identification number
    private int patientID;

    // Patient's full name
    private String name;

    // Patient's age
    private int age;

    // Patient's gender
    private String gender;

    // Patient's medical diagnosis
    private String diagnosis;

    // Patient's contact number
    private String contactNumber;

    // Constructor to initialize a new patient
    public Patient(int patientID, String name, int age,
                   String gender, String diagnosis, String contactNumber) {

        // Validate the patient ID
        if (patientID <= 0) {
            throw new IllegalArgumentException("Patient ID must be positive.");
        }

        // Validate the patient's name
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name cannot be empty.");
        }

        // Validate the patient's age
        if (age < 0 || age > 130) {
            throw new IllegalArgumentException("Invalid patient age.");
        }

        // To Store the patient's information
        this.patientID = patientID;
        this.name = name.trim();
        this.age = age;
        this.gender = gender;
        this.diagnosis = diagnosis;
        this.contactNumber = contactNumber;
    }

    // To Return the patient's ID
    public int getPatientID() {
        return patientID;
    }

    // Return the patient's name
    public String getName() {
        return name;
    }

    // Return the patient's age
    public int getAge() {
        return age;
    }

    // Return the patient's gender
    public String getGender() {
        return gender;
    }

    // Return the patient's diagnosis
    public String getDiagnosis() {
        return diagnosis;
    }

    // Return the patient's contact number
    public String getContactNumber() {
        return contactNumber;
    }

    // To Display all patient information
    @Override
    public String toString() {
        return "Patient ID: " + patientID +
                "\nName: " + name +
                "\nAge: " + age +
                "\nGender: " + gender +
                "\nDiagnosis: " + diagnosis +
                "\nContact Number: " + contactNumber;
    }
}

