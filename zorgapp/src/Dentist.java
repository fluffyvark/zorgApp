class Dentist extends User {
    public Dentist(int userID, String userName) {
        super(userID, userName);
    }

    @Override
    public String getRoleName() {
        return "Dentist";
    }

    @Override
    public boolean canAddMedication() {
        return false;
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
        return false;
    }

    @Override
    public boolean canSeePainKillers() {
        return true;
    }
}
