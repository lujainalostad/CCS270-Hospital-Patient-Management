public class PatientGenerator {

    public static Patient createPatient(int id) {
        return new Patient(id, "Test Patient " + id, 30,
                "Female", "Routine Checkup", "50000000");
    }

    public static Patient[] generatePatients(int count) {
        Patient[] patients = new Patient[count];

        for (int i = 0; i < count; i++) {
            patients[i] = createPatient(i + 1);
        }

        return patients;
    }
}
