abstract class User {
    private final int userID;
    private final String userName;

    public User(int userID, String userName) {
        this.userID = userID;
        this.userName = userName;
    }

    public int getUserID() {
        return userID;
    }

    public String getUserName() {
        return userName;
    }

    public abstract String getRoleName();

    public abstract boolean canAddMedication();

    public abstract boolean canSeePainKillers();

    public abstract boolean canSeeNonPainKillers();

    public abstract boolean canRemoveMedication();

    public abstract boolean canAddLungCapacity();
}