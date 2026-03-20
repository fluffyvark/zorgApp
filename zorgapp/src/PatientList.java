import java.time.LocalDate;

class PatientList {
    private final Patient[] patients;
    private Patient currentPatient;

    PatientList() {
        patients = new Patient[3];

        patients[0] = new Patient(9001, "Van Puffelen", "Pierre", LocalDate.of(2000, 2, 29),
                1.80, 80);

        patients[1] = new Patient(9002, "Gerken", "Jeroen", LocalDate.of(2000, 2, 29),
                1.80, 80);

        patients[2] = new Patient(9003, "Andersom", "Frederik", LocalDate.of(2000, 2, 29),
                1.80, 80);

        currentPatient = patients[0];
    }

    Patient[] getPatients() {
        return patients;
    }

    Patient getCurrentPatient() {
        return currentPatient;
    }

    boolean selectById (int id) {
        for (Patient patient : patients) {
            if(patient.getID() == id) {
                currentPatient = patient;
                return true;
            }
        }
        return false;
    }
}
