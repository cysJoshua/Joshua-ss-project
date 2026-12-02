import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class BankAccountSnapshotDemo {
    public static void main(String[] args) {
        BankAccountSnapshot snap1 = new BankAccountSnapshot("ACC-101", "ngn", new BigDecimal("250.0"), 5);
        BankAccountSnapshot snap2 = new BankAccountSnapshot("ACC-101", "NGN", new BigDecimal("250.00"), 5);

        System.out.println(snap1);
        System.out.println(snap2);
        System.out.println(snap1.equals(snap2));
        System.out.println(snap1.hashCode() == snap2.hashCode());
    }
}

final class BankAccountSnapshot {
    private final String accountId;
    private final String isoCurrency;
    private final BigDecimal closingBalance;
    private final int transactionCount;

    public BankAccountSnapshot(String accountId, String isoCurrency, BigDecimal closingBalance, int transactionCount) {
        Objects.requireNonNull(accountId, "accountId cannot be null");
        Objects.requireNonNull(isoCurrency, "isoCurrency cannot be null");
        Objects.requireNonNull(closingBalance, "closingBalance cannot be null");

        if (accountId.isBlank()) {
            throw new IllegalArgumentException("accountId cannot be blank");
        }

        String cleanCurrency = isoCurrency.trim().toUpperCase();
        if (cleanCurrency.length() != 3) {
            throw new IllegalArgumentException("isoCurrency must be 3 letters");
        }

        if (closingBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("closingBalance cannot be negative");
        }

        if (transactionCount < 0) {
            throw new IllegalArgumentException("transactionCount cannot be negative");
        }

        this.accountId = accountId;
        this.isoCurrency = cleanCurrency;
        this.closingBalance = closingBalance.setScale(2, RoundingMode.HALF_UP);
        this.transactionCount = transactionCount;
    }

    public String getAccountId() { return accountId; }
    public String getIsoCurrency() { return isoCurrency; }
    public BigDecimal getClosingBalance() { return closingBalance; }
    public int getTransactionCount() { return transactionCount; }

    @Override
    public String toString() {
        return accountId + " | " + isoCurrency + " | " + closingBalance + " | " + transactionCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BankAccountSnapshot)) return false;

        BankAccountSnapshot other = (BankAccountSnapshot) o;
        return transactionCount == other.transactionCount
                && accountId.equals(other.accountId)
                && isoCurrency.equals(other.isoCurrency)
                && closingBalance.compareTo(other.closingBalance) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountId, isoCurrency, closingBalance, transactionCount);
    }
}
