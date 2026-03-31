class GeneralPractitioner extends User {
    public GeneralPractitioner(int userID, String userName) {
        super(userID, userName);
    }

    @Override
    public String getRoleName() {
        return "General Practitioner";
    }

    @Override
    public boolean canAddMedication() {
        return true;
    }

    public boolean canRemoveMedication() {
        return true;
    }

    @Override
    public boolean canAddLungCapacity() {
        return true;
    }

    @Override
    public boolean canSeeNonPainKillers() {
        return true;
    }

    @Override
    public boolean canSeePainKillers() {
        return true;
    }
}