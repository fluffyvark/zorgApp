import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

class Patient {
   static final int RETURN       = 0;
   static final int SURNAME      = 1;
   static final int FIRSTNAME    = 2;
   static final int DATEOFBIRTH  = 3;
   static final int AGE          = 4;

   int       id;
   String    surname;
   String    firstName;
   LocalDate dateOfBirth;
   double weight;
   double length;
   double lungCapacity;

   private final List<Medication> medication = new ArrayList<>();

    /**
     * Constructor
     */
    Patient(int id, String surname, String firstName, LocalDate dateOfBirth, double length, double weight) {
        this.id = id;
        this.surname = surname;
        this.firstName = firstName;
        this.dateOfBirth = dateOfBirth;
        this.length = length;
        this.weight = weight;
    }

    String getSurname() {
        return surname;
    }
    String getFirstName() {
        return firstName;
    }
    int getID() {
        return id;
    }
    double getBMI() {
        return weight / (length * length);
    }
    int getAge() {
        LocalDate today = LocalDate.now();
        Period age = Period.between(dateOfBirth, today);
        return age.getYears();
    }

    public void addMedication(String name, String dosage, String notes) {
        medication.add(new Medication(name, dosage, notes));
    }

    public void updateMedicationDosage(String name, String newDosage) {
        for (Medication m : medication) {
            if(m.getName().equalsIgnoreCase(name)) {
                m.setDosage(newDosage);
                System.out.print("Dosage updated for: " + name);
                return;
            }
        }
        System.out.print("Medication not found");
    }

    public void removeMedication(String name) {
        for(int i = 0; i < medication.size(); i++) {
            if (medication.get(i).getName().equalsIgnoreCase(name)) {
                medication.remove(i);
                System.out.println("Medication has been successfully removed");
                return;
            }
        }
        System.out.println("medication not found");
    }

    public void addLungCapacity(double lungCapacity) {
        this.lungCapacity = lungCapacity;
    }



    void viewData() {
        System.out.format("===== Patient id=%d ==============================\n", id);
        System.out.format("%-17s %s\n", "Surname:", surname);
        System.out.format("%-17s %s\n", "firstName:", firstName);
        System.out.format("%-17s %s\n", "Date of birth:", dateOfBirth);
        System.out.format("%-17s %.2f\n", "Bmi:", getBMI());
        System.out.format("%-17s %s\n", "Age:", getAge());
        System.out.format("%-17s %s\n", "Lung capacity:", lungCapacity + " Liters");
        System.out.format("%-17s %s\n", "Medication and Dosage:", medication);
    }

    /**
     * Shorthand for a Patient's full name
     */
    String fullName() {
        return String.format("%s %s [%s]", firstName, surname, dateOfBirth.toString());
    }
}
