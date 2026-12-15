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

    // Emil staff meny

    public static void staffMenu(Scanner scanner, Register register) {

        while (true) {
            System.out.println("\n=== Staff Menu ===");
            System.out.println("1. Show animals");
            System.out.println("2. Search animals");
            System.out.println("3. Add animal");
            System.out.println("4. Update animal");
            System.out.println("5. Remove animal");
            System.out.println("0. Back");
            System.out.print("Choose an option: ");

            int choice = readNumber(scanner);

            if (choice == 1) {
                register.showAll();

            } else if (choice == 2) {
                System.out.print("Enter animal name or status to search: ");
                String keyword = scanner.nextLine();
                register.searchAnimal(keyword);

            } else if (choice == 3) {
                System.out.print("Dog or Cat? ");
                String type = scanner.nextLine();
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Age: ");
                int age = readNumber(scanner);
                System.out.print("Status: ");
                String status = scanner.nextLine();

                if (age < 0) {
                    System.out.println("Age cannot be negative!");
                } else if (type.equalsIgnoreCase("dog")) {
                    register.addAnimal(new Dog(name, age, status));
                } else if (type.equalsIgnoreCase("cat")) {
                    register.addAnimal(new Cat(name, age, status));
                } else {
                    System.out.println("Invalid type! Write Dog or Cat.");
                }

            } else if (choice == 4) {
                register.showAll();
                System.out.print("Enter animal number to update: ");
                int number = readNumber(scanner);
                System.out.print("New name: ");
                String name = scanner.nextLine();
                System.out.print("New age: ");
                int age = readNumber(scanner);
                System.out.print("New status: ");
                String status = scanner.nextLine();
                register.updateAnimal(number, name, age, status);

            } else if (choice == 5) {
                register.showAll();
                System.out.print("Enter animal number to remove: ");
                int number = readNumber(scanner);
                register.removeAnimal(number);

            } else if (choice == 0) {
                System.out.println("Returning to main menu...");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }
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