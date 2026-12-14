import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Kristoffer start menu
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