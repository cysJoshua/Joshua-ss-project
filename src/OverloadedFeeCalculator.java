import java.math.BigDecimal;
import java.math.RoundingMode;

public class OverloadedFeeCalculator {

    public static BigDecimal calculateFee(BigDecimal amount) {
        BigDecimal rate = new BigDecimal("0.029");
        BigDecimal fixedFee = new BigDecimal("0.30");
        BigDecimal fee = amount.multiply(rate).add(fixedFee);
        return fee.setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateFee(BigDecimal amount, BigDecimal customRatePercent) {
        BigDecimal rate = customRatePercent.divide(new BigDecimal("100"), 6, RoundingMode.HALF_UP);
        BigDecimal fee = amount.multiply(rate);
        return fee.setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateFee(BigDecimal amount, BigDecimal customRatePercent,
                                          BigDecimal fixedFeeDollars, BigDecimal maxCapDollars) {
        BigDecimal rate = customRatePercent.divide(new BigDecimal("100"), 6, RoundingMode.HALF_UP);
        BigDecimal fee = amount.multiply(rate).add(fixedFeeDollars);
        fee = fee.setScale(2, RoundingMode.HALF_UP);

        if (fee.compareTo(maxCapDollars) > 0) {
            return maxCapDollars.setScale(2, RoundingMode.HALF_UP);
        }
        return fee;
    }

    public static void main(String[] args) {
        BigDecimal transaction = new BigDecimal("1000.00");

        BigDecimal fee1 = calculateFee(transaction);
        System.out.println("Standard Fee: $" + fee1);

        BigDecimal fee2 = calculateFee(transaction, new BigDecimal("1.5"));
        System.out.println("Custom Rate Fee (1.5%): $" + fee2);

        BigDecimal fee3 = calculateFee(transaction, new BigDecimal("3.5"),
                new BigDecimal("0.50"), new BigDecimal("25.00"));
        System.out.println("Capped Fee: $" + fee3);
    }
}
