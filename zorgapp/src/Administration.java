import java.time.LocalDate;
import java.util.Scanner;

/**
 * class Administration represents the core of the application by showing
 * the main menu, from where all other functionality is accessible, either
 * directly or via sub-menus.
 * An Administration instance needs a User as input, which is passed via the
 * constructor to the data member 'currentUser'.
 * The patient data is available via the data member currentPatient.
 */
class Administration {
    static final int STOP = 0;
    static final int VIEW = 1;
    static final int ENTERID = 2;
    static final int PATIENTLIST = 3;
    static final int ADDMEDICATION = 4;

    Patient currentPatient;             // The currently selected patient
    Patient[] patients;
    User currentUser;                   // the current user of the program.

    /**
     * Constructor
     */

   Administration(User user) {
        currentUser = user;

        patients = new Patient[3];

        patients[0] = new Patient(9001, "Van Puffelen", "Pierre", LocalDate.of(2000, 2, 29),
                1.80, 80);

        patients[1] = new Patient(9002, "Gerken", "Jeroen", LocalDate.of(2000, 2, 29),
                1.80, 80);

        patients[2] = new Patient(9003, "Andersom", "Frederik", LocalDate.of(2000, 2, 29),
                1.80, 80);

        currentPatient = patients[0];

        System.out.format("Current user: [%d] %s\n", user.getUserID(), user.getUserName());
    }



    void menu() {
        var scanner = new Scanner(System.in);  // User input via this scanner.

        boolean nextCycle = true;
        while (nextCycle) {
            System.out.format("%s\n", "=".repeat(80));
            System.out.format("Current patient: %s\n", currentPatient.fullName());

            /*
             Print menu on screen
            */
            System.out.format("%d:  STOP\n", STOP);
            System.out.format("%d:  View patient data\n", VIEW);
            System.out.format("%d:  Enter patient ID\n", ENTERID);
            System.out.format("%d:  View patients list\n", PATIENTLIST);
            System.out.format("%d:  Add Medication\n", ADDMEDICATION);

            System.out.print("enter #choice: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case STOP: // interrupt the loop
                    nextCycle = false;
                    break;

                case VIEW:
                    currentPatient.viewData();
                    break;

                case ENTERID:
                    System.out.print("Enter patient ID: ");
                    int enterID = scanner.nextInt();

                    boolean found = false;

                    for(int i = 0; i < patients.length; i++) {
                        if (patients[i].getID() == enterID) {
                            currentPatient = patients[i];
                            found = true;
                            System.out.println("patient selected:" + currentPatient.fullName());
                        }
                    }

                    if (found == false) {
                        System.out.println("Patient not found.");
                    }
                    break;

                case PATIENTLIST:
                    patientList.display();
                    System.out.println("List of all patients: ");

                    for(int i = 0; i < patients.length; i++)
                        System.out.println(patients[i].getID() + " -- " + patients[i].fullName());
                    break;

                default:
                    System.out.println("Please enter a *valid* digit");
                    break;

                case ADDMEDICATION:
                    scanner.nextLine();

                    System.out.print("Medication name: ");
                    String name = scanner.nextLine();

                    System.out.print("Dosage: ");
                    String dosage = scanner.nextLine();

                    currentPatient.addMedication(name, dosage);

                    System.out.print("Medication added: ");
                    break;
            }
        }
    }
}
