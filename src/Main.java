import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Register register = new Register();
        while (true) {
            System.out.println("=== Animal Shelter ===");
            System.out.println("1. Guest");
            System.out.println("2. Staff");
            System.out.println("0. Exit");
            System.out.println("Enter a number to proceed:");

            int choice = readNumber(scanner);

            if (choice == 1) {
                guestMenu(scanner, register);        

            } else if (choice == 2) {
                System.out.println("Enter password: ");
                String password = scanner.nextLine();

                if (password.equals("1234")) {
                    staffMenu(scanner, register);
                } else {
                    System.out.println("Incorrect password!");
                }

            } else if (choice == 0) {
                System.out.println("Exiting...");
                break;

            } else {
                System.out.println("Please enter a valid number!");
            }
            
        }
    }

    public void guestMenu() {
        // Ghada guest meny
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