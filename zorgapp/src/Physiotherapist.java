class Physiotherapist extends User {
    public Physiotherapist(int userID, String userName) {
        super(userID, userName);
    }

    @Override
    public String getRoleName() { return "Physiotherapist"; }

    @Override
    public boolean canAddMedication() {
        return false;
    }

    public boolean canRemoveMedication() {
        return false;
    }

    @Override
    public boolean canAddLungCapacity() {
        return true;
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