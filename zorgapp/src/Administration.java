import java.util.List;
import java.util.Scanner;

class Administration {
    static final int STOP = 0;
    static final int SELECTUSER = 1;
    static final int VIEW = 2;
    static final int ENTERID = 3;
    static final int PATIENTLIST = 4;
    static final int ADDMEDICATION = 5;
    static final int REMOVEMEDICATION = 6;
    static final int ADDLUNGCAPACITY = 7;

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
            System.out.format("%d:  Select another user\n", SELECTUSER);
            System.out.format("%d:  View patient data\n", VIEW);
            System.out.format("%d:  Enter patient ID\n", ENTERID);
            System.out.format("%d:  View patients list\n", PATIENTLIST);
            System.out.format("%d:  Add Medication\n", ADDMEDICATION);
            System.out.format("%d:  Remove Medication\n", REMOVEMEDICATION);
            System.out.format("%d:  Add Lung Capacity\n", ADDLUNGCAPACITY);

            System.out.print("enter #choice: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case STOP: // interrupt the loop
                    nextCycle = false;
                    break;

                case SELECTUSER:
                    currentUser = UserSelectScreen.selectUser(scanner);
                    System.out.format("Current user: [%d] %s\n",
                            currentUser.getUserID(), currentUser.getUserName());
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
                    List<String> medicationOptions = Medication.getMedicationOptionsFor(currentUser);
                    if (!currentUser.canAddMedication()) {
                        System.out.println("You are not allowed to add medication.");
                        break;
                    }
                    scanner.nextLine();

                    System.out.println("Choose medication:");
                    int optionNumber = 1;
                    if (currentUser.canSeePainKillers()) {
                        System.out.println("Pain killers:");
                        for (String option : Medication.getPainkillerOptions()) {
                            System.out.println(optionNumber + ": " + option);
                            optionNumber++;
                        }
                    }

                    if (currentUser.canSeeNonPainKillers()) {
                        System.out.println("Non-pain killers:");
                        for (String option : Medication.getNonPainkillerOptions()) {
                            System.out.println(optionNumber + ": " + option);
                            optionNumber++;
                        }
                    }

                    System.out.println(optionNumber + ": " + Medication.CUSTOM_MEDICATION_OPTION);

                    int medicationChoice = scanner.nextInt();
                    scanner.nextLine();

                    if (medicationChoice < 1 || medicationChoice > medicationOptions.size()) {
                        System.out.println("Invalid medication choice.");
                        break;
                    }

                    String name;
                    if (Medication.CUSTOM_MEDICATION_OPTION.equals(medicationOptions.get(medicationChoice - 1))) {
                        System.out.print("Enter medication: ");
                        name = scanner.nextLine();
                    } else {
                        name = medicationOptions.get(medicationChoice - 1);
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
                    if (!currentUser.canRemoveMedication()) {
                        System.out.println("You are not allowed to remove medication!");
                        break;
                    }
                    scanner.nextLine();

                    System.out.print("Enter medication to remove: ");
                    String medicationName = scanner.nextLine();

                    currentPatient.removeMedication(medicationName);
                    break;

                case ADDLUNGCAPACITY:
                    if(!currentUser.canAddLungCapacity()) {
                        System.out.println("You are not allowed to add lung capacity!");
                        break;
                    }

                    System.out.print("Add lung capacity (In Liters):");
                    double lungCapacity = scanner.nextDouble();

                    currentPatient.addLungCapacity(lungCapacity);
                    System.out.println("Lung capacity added!");
                    break;

            }
        }
    }
}
