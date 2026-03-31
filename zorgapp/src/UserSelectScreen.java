import java.util.Scanner;

class UserSelectScreen {
    static User selectUser(Scanner scanner) {
        User[] users = {
                new GeneralPractitioner(1, "Mart ElCamera (General Practitioner)"),
                new GeneralPractitioner(2, "Gerkje Fries (General Practitioner)"),
                new Physiotherapist(3, "Johan de Boer (Physiotherapist)"),
                new Dentist(4, "Peter Flenkings (Dentist)"),
                new Pharmacist(5, "Noah Nickolai (Pharmacists)")
        };

        System.out.println("Select a user: ");
        for (int i = 0; i < users.length; i++) {
            System.out.println((i + 1) + ":" + " - " + users[i].getUserName());
        }

        System.out.print("Choice: ");
        int choice = scanner.nextInt();

        return users[choice - 1];
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User selectedUser = selectUser(scanner);
        Administration administration = new Administration(selectedUser);
        administration.menu();
    }
}
