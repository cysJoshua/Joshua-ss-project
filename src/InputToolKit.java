import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class InputToolKit {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int age = readIntInRange("Enter your age (1 to 100): ", 1, 120);
        System.out.println("You entered: " + age);

        BigDecimal min = new BigDecimal("1.00");
        BigDecimal max = new BigDecimal("500.00");
        BigDecimal price = readMoneyInRange("Enter a price (1.00 to 500.00): ", min, max);
        System.out.println("You entered: $" + price);

        boolean answer = readYesNo("Do you want to continue? (y/n): ");
        System.out.println("You entered: " + answer);
    }

    public static int readIntInRange(String prompt, int min, int max) {
        Scanner input = new Scanner(System.in);
        int number = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            String userText = input.nextLine();

            try {
                number = Integer.parseInt(userText);

                if (number >= min && number <= max) {
                    valid = true;
                } else {
                    System.out.println("Error: Number must be between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer.");
            }
        }

        return number;
    }

    public static BigDecimal readMoneyInRange(String prompt, BigDecimal min, BigDecimal max) {
        Scanner input = new Scanner(System.in);
        BigDecimal amount = BigDecimal.ZERO;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            String userText = input.nextLine();

            try {
                amount = new BigDecimal(userText);

                if (amount.compareTo(min) >= 0 && amount.compareTo(max) <= 0) {
                    amount = amount.setScale(2, RoundingMode.HALF_UP);
                    valid = true;
                } else {
                    System.out.println("Error: Amount must be between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid decimal number.");
            }
        }

        return amount;
    }

    public static boolean readYesNo(String prompt) {
        Scanner input = new Scanner(System.in);
        boolean result = false;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            String userText = input.nextLine();

            if (userText.equalsIgnoreCase("y") || userText.equalsIgnoreCase("yes")) {
                result = true;
                valid = true;
            } else if (userText.equalsIgnoreCase("n") || userText.equalsIgnoreCase("no")) {
                result = false;
                valid = true;
            } else {
                System.out.println("Error: Please enter y, yes, n, or no.");
            }
        }

        return result;
    }
}
