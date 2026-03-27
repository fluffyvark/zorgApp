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
}
