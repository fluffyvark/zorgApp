import java.util.Scanner;

class PatientSelectScreen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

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

        User selectedUser = users[choice - 1];
        Administration administration = new Administration(selectedUser);
        administration.menu();
    }
}