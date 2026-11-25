import java.math.BigDecimal;
import java.math.RoundingMode;

public class  LoanAmortizationEngine{

    public static BigDecimal calculateMonthlyInterest(BigDecimal currentBalance, BigDecimal annualRatePercent) {
        BigDecimal monthlyRate = annualRatePercent
                .divide(new BigDecimal("100"), 10, RoundingMode.HALF_UP)
                .divide(new BigDecimal("12"), 10, RoundingMode.HALF_UP);

        return currentBalance.multiply(monthlyRate).setScale(2, RoundingMode.HALF_UP);
    }

    public static void printSchedule(BigDecimal principal, BigDecimal annualRatePercent, int months) {
        BigDecimal remainingBalance = principal.setScale(2, RoundingMode.HALF_UP);
        BigDecimal standardMonthlyPrincipal = principal.divide(new BigDecimal(months), 2, RoundingMode.HALF_UP);
        BigDecimal totalInterest = BigDecimal.ZERO;

        for (int month = 1; month <= months; month++) {
            BigDecimal openingBalance = remainingBalance;
            BigDecimal monthlyInterest = calculateMonthlyInterest(openingBalance, annualRatePercent);

            BigDecimal monthlyPrincipal = (month == months) ? openingBalance : standardMonthlyPrincipal;

            BigDecimal monthlyTotalPayment = monthlyPrincipal.add(monthlyInterest);
            BigDecimal closingBalance = openingBalance.subtract(monthlyPrincipal);

            totalInterest = totalInterest.add(monthlyInterest);

            System.out.printf("Month %d | Opening: $%s | Principal: $%s | Interest: $%s | Payment: $%s | Closing: $%s%n",
                    month, openingBalance, monthlyPrincipal, monthlyInterest, monthlyTotalPayment, closingBalance);

            remainingBalance = closingBalance;
        }

        System.out.println("Total Interest Paid: $" + totalInterest.setScale(2, RoundingMode.HALF_UP));
    }

    public static void main(String[] args) {
        BigDecimal principal = new BigDecimal("12000.00");
        BigDecimal annualRate = new BigDecimal("12.00");
        int months = 6;

        printSchedule(principal, annualRate, months);
    }
}
