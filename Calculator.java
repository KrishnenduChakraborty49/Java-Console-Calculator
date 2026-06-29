import java.util.Scanner;

/**
 * Java Console Calculator Application
 * 
 * Provides basic arithmetic operations: Addition, Subtraction, Multiplication, Division.
 * Handles inputs dynamically in a loop and performs input validation.
 */
public class Calculator {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("========================================");
        System.out.println("        Java Console Calculator         ");
        System.out.println("========================================");

        while (running) {
            printMenu();
            System.out.print("Choose an option (1-5): ");
            String choiceInput = scanner.nextLine().trim();

            if (choiceInput.equals("5")) {
                running = false;
                System.out.println("\nThank you for using the Calculator. Goodbye!");
                break;
            }

            int choice;
            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                continue;
            }

            if (choice < 1 || choice > 5) {
                System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                continue;
            }

            System.out.print("Enter first number: ");
            double num1 = getNumber(scanner);

            System.out.print("Enter second number: ");
            double num2 = getNumber(scanner);

            System.out.println("\n-----------------------------");
            switch (choice) {
                case 1:
                    System.out.printf("Result: %.4f + %.4f = %.4f\n", num1, num2, add(num1, num2));
                    break;
                case 2:
                    System.out.printf("Result: %.4f - %.4f = %.4f\n", num1, num2, subtract(num1, num2));
                    break;
                case 3:
                    System.out.printf("Result: %.4f * %.4f = %.4f\n", num1, num2, multiply(num1, num2));
                    break;
                case 4:
                    if (num2 == 0) {
                        System.out.println("Error: Division by zero is undefined.");
                    } else {
                        System.out.printf("Result: %.4f / %.4f = %.4f\n", num1, num2, divide(num1, num2));
                    }
                    break;
                default:
                    System.out.println("Unknown operation selection.");
            }
            System.out.println("-----------------------------\n");
        }
        scanner.close();
    }

    /**
     * Prints the user option menu
     */
    private static void printMenu() {
        System.out.println("Select Operation:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Exit");
    }

    /**
     * Obtains a valid double from the console input
     */
    private static double getNumber(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid numeric input. Please enter a valid number: ");
            }
        }
    }

    /**
     * Addition operation
     */
    public static double add(double a, double b) {
        return a + b;
    }

    /**
     * Subtraction operation
     */
    public static double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Multiplication operation
     */
    public static double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Division operation
     */
    public static double divide(double a, double b) {
        return a / b;
    }
}
