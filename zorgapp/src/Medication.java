import java.util.ArrayList;
import java.util.List;

public class Medication {
    public static final String CUSTOM_MEDICATION_OPTION = "Insert medication not in list";

    private final String name;
    private String dosage;
    private String notes;

    private static final List<String> NONPAINKILLER_OPTIONS = new ArrayList<>();
    private static final List<String> PAINKILLER_OPTIONS = new ArrayList<>();
    private static final List<String> DOSAGE_OPTIONS = new ArrayList<>();

    static {
        PAINKILLER_OPTIONS.add("Paracetamol");  //painkiller
        PAINKILLER_OPTIONS.add("Ibuprofen");    //painkiller
        PAINKILLER_OPTIONS.add("oxicodon");     //painkiller

        NONPAINKILLER_OPTIONS.add("oxazepam");

        DOSAGE_OPTIONS.add("50mg");
        DOSAGE_OPTIONS.add("100mg");
        DOSAGE_OPTIONS.add("150mg");
        DOSAGE_OPTIONS.add("200mg");
        DOSAGE_OPTIONS.add("add another dosage");
    }

    public Medication(String name, String dosage, String notes) {
        this.name = name;
        this.dosage = dosage;
        this.notes = notes;
    }

    public String getName() {
        return name;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public static List<String> getMedicationOptionsFor(User user) {
        List<String> visibleOptions = new ArrayList<>();
        if (user.canSeePainKillers()) {
            visibleOptions.addAll (PAINKILLER_OPTIONS);
        }
        if (user.canSeeNonPainKillers()) {
            visibleOptions.addAll (NONPAINKILLER_OPTIONS);
        }
        visibleOptions.add(CUSTOM_MEDICATION_OPTION);
        return visibleOptions;
    }

    public static List<String> getPainkillerOptions() {
        return PAINKILLER_OPTIONS;
    }

    public static List<String> getNonPainkillerOptions() {
        return NONPAINKILLER_OPTIONS;
    }

    public static List<String> getDosageOptions() {
        return DOSAGE_OPTIONS;
    }

    @Override
    public String toString() {
        return name + " | Dosage: " + dosage + " | Notes: " + notes;
    }
}
