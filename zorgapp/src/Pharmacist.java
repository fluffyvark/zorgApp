class Pharmacist extends User {
    public Pharmacist(int userID, String userName) {
        super(userID, userName);
    }

    @Override
    public String getRoleName() {
        return "Pharmacist";
    }

    @Override
    public boolean canAddMedication() {
        return true;
    }

    public boolean canRemoveMedication() {
        return false;
    }

    @Override
    public boolean canAddLungCapacity() {
        return false;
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