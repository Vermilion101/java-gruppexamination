import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Kristoffer start menu
    }

        // Ghada guest meny

    public static void guestMenu(Scanner scanner, Register register) {

        while (true) {
            System.out.println("\n=== Guest Menu ===");
            System.out.println("1. Show animals");
            System.out.println("2. Search animals");
            System.out.println("0. Back");
            System.out.print("Choose an option (1, 2 or 0): ");

            int choice = readNumber(scanner);

            if (choice == 1) {
                register.showAll();

            } else if (choice == 2) {
                System.out.print("Enter animal name or status to search: ");
                String keyword = scanner.nextLine();

                register.searchAnimal(keyword);

            } else if (choice == 0) {
                System.out.println("Returning to main menu...");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }
    }




    public void staffMenu() {
        // Emil 1. show all 2. search animal och 0. Exit (samma som guest)
    }

    public static int readNumber(Scanner scanner) {

        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }


}