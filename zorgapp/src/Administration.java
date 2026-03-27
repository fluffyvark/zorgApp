import java.util.Currency;
import java.util.Scanner;

class Administration {
    static final int STOP = 0;
    static final int SELECTUSER = 1;
    static final int VIEW = 2;
    static final int ENTERID = 3;
    static final int PATIENTLIST = 4;
    static final int ADDMEDICATION = 5;
    static final int REMOVEMEDICATION = 6;

    Patient currentPatient;             // The currently selected patient
    PatientList patientList;
    User currentUser;                   // the current user of the program.


   Administration(User user) {
        currentUser = user;
        patientList = new PatientList();
        currentPatient = patientList.getCurrentPatient();
        System.out.format("Current user: [%d] %s\n", user.getUserID(), user.getUserName());
    }

    void menu() {
        var scanner = new Scanner(System.in);  // User input via this scanner.

        boolean nextCycle = true;
        while (nextCycle) {
            System.out.format("%s\n", "=".repeat(80));
            System.out.format("Current patient: %s\n", currentPatient.fullName());


            System.out.format("%d:  STOP\n", STOP);
            System.out.format("%d:  Select another user\n");
            System.out.format("%d:  View patient data\n", VIEW);
            System.out.format("%d:  Enter patient ID\n", ENTERID);
            System.out.format("%d:  View patients list\n", PATIENTLIST);
            System.out.format("%d:  Add Medication\n", ADDMEDICATION);
            System.out.format("%d:  Remove Medication\n", REMOVEMEDICATION);

            System.out.print("enter #choice: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case STOP: // interrupt the loop
                    nextCycle = false;
                    break;

                case SELECTUSER:


                    break;

                case VIEW:
                    currentPatient.viewData();
                    break;

                case ENTERID:
                    System.out.print("Enter patient ID: ");
                    int enterID = scanner.nextInt();

                    boolean found;

                    found = patientList.selectById(enterID);
                    if (found) {
                        currentPatient = patientList.getCurrentPatient();
                        System.out.println("patient selected: " + currentPatient.fullName());
                    }

                    if (!found) {
                        System.out.println("Patient not found.");
                    }
                    break;

                case PATIENTLIST:
                    System.out.println("List of all patients: ");

                    for (Patient patient : patientList.getPatients())
                        System.out.println(patient.getID() + " -- " + patient.fullName());
                    break;

                case ADDMEDICATION:
                    if (!currentUser.canAddMedication()) {
                        System.out.println("You are not allowed to add medication.");
                        break;
                    }
                    scanner.nextLine();

                    System.out.println("Choose medication:");
                    for (int i = 0; i < Medication.getMedicationOptions().size(); i++) {
                        System.out.println((i + 1) + ": " + Medication.getMedicationOptions().get(i));
                    }

                    int medicationChoice = scanner.nextInt();
                    scanner.nextLine();

                    String name;
                    if (medicationChoice == 5) {
                        System.out.print("Enter medication: ");
                        name = scanner.nextLine();
                    } else {
                        name = Medication.getMedicationOptions().get(medicationChoice - 1);
                    }

                    System.out.println("Choose dosage:");
                    for (int i = 0; i < Medication.getDosageOptions().size(); i++) {
                        System.out.println((i + 1) + ": " + Medication.getDosageOptions().get(i));
                }
                    int dosageChoice = scanner.nextInt();
                    scanner.nextLine();

                    String dosage;
                    if(dosageChoice == 5) {
                        System.out.print("Enter dosage: ");
                        dosage = scanner.nextLine();
                    } else {
                        dosage = Medication.getDosageOptions().get(dosageChoice - 1);
                    }

                    System.out.print("add notes (if none, type: X): ");
                    String notes = scanner.nextLine();

                    currentPatient.addMedication(name, dosage, notes);
                    System.out.println("medication added.");
                    break;

                case REMOVEMEDICATION:
                    scanner.nextLine();

                    System.out.print("Enter medication to remove: ");
                    String medicationName = scanner.nextLine();

                    currentPatient.removeMedication(medicationName);
                    break;
            }
        }
    }
}
