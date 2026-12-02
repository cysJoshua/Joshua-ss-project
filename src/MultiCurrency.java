import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class MultiCurrency {

    public static BigDecimal convert(BigDecimal amount, BigDecimal rate) {
        return amount.multiply(rate).setScale(6, RoundingMode.HALF_UP);
    }

    public static BigDecimal settle(BigDecimal amount)
    {
        return amount.setScale(2, RoundingMode.HALF_UP);
    }

    // the complier checkes weather the user typed an int or e.g "banana"
    public static BigDecimal getValidAmount(Scanner scanner) {
        while (true) {
            System.out.print("Enter USD amount: ");
            try {
                return new BigDecimal(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
