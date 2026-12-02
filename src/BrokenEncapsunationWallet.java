import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class BrokenEncapsulationWallet {
    private final String merchantName;
    private BigDecimal balance;
    private final List<String> auditLog = new ArrayList<>();

    public BrokenEncapsulationWallet(String merchantName, BigDecimal initialBalance) {
        this.merchantName = merchantName; // Fix 1: Added 'this.'
        this.balance = initialBalance.setScale(2, RoundingMode.HALF_UP);
        this.auditLog.add("Opened with $" + this.balance);
    }

    public void deposit(BigDecimal amount) {
        BigDecimal clean = amount.setScale(2, RoundingMode.HALF_UP);
        this.balance = this.balance.add(clean);
        this.auditLog.add("Deposited $" + clean);
    }

    public void withdraw(BigDecimal amount) {
        BigDecimal clean = amount.setScale(2, RoundingMode.HALF_UP);

        // Fix 3: Block overdraft
        if (clean.compareTo(this.balance) > 0) {
            throw new IllegalArgumentException("Insufficient funds");
        }

        // Fix 2: Save the result of subtract()
        this.balance = this.balance.subtract(clean);
        this.auditLog.add("Withdrew $" + clean);
    }

    public String getMerchantName() {
        return merchantName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    // Fix 4: Return a read-only copy
    public List<String> getAuditLog() {
        return List.copyOf(this.auditLog);
    }

    // Fix 5: setBalance() removed

    public static void main(String[] args) {
        BrokenEncapsulationWallet wallet = new BrokenEncapsulationWallet(
                "Horizon Freight Ltd", new BigDecimal("500.00")
        );

        System.out.println("1. Merchant Name: " + wallet.getMerchantName());

        wallet.withdraw(new public class BrokenEncapsunationWallet {
        }
        BigDecimal("150.00"));
        System.out.println("2. Balance after $150.00 withdrawal: $" + wallet.getBalance());

        try {
            wallet.withdraw(new BigDecimal("9999.00"));
        } catch (IllegalArgumentException e) {
            System.out.println("3. [PASS] Overdraft blocked");
        }

        try {
            wallet.getAuditLog().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("4. [PASS] Audit log protected");
        }
    }
}
