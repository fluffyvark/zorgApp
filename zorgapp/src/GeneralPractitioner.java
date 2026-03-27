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
}