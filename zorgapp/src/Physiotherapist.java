class Physiotherapist extends User {
    public Physiotherapist(int userID, String userName) {
        super(userID, userName);
    }

    @Override
    public String getRoleName() {
        return "Physiotherapist";
    }

    @Override
    public boolean canAddMedication() {
        return false;
    }
}