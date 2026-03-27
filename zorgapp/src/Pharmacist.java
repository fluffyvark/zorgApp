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
}