import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class MerrchantOnboardingDemo {
    public static void main(String[] args) {
        MerchantAccount m1 = new MerchantAccount("M-101", "Bright Tech");
        System.out.println(m1);

        m1.completeKycVerification(new BigDecimal("5000.00"));
        System.out.println("After KYC: " + m1);

        MerchantAccount starter = MerchantAccount.createUnverifiedStarter("M-102", "Corner Shop");
        MerchantAccount enterprise = MerchantAccount.createVerifiedEnterprise("M-103", "Global Corp");

        System.out.println(starter);
        System.out.println(enterprise);
    }
}

class MerchantAccount {
    private final String merchantId;
    private final String legalName;
    private BigDecimal dailyTransferLimit;
    private boolean kycVerified;

    public MerchantAccount(String merchantId, String legalName, BigDecimal dailyTransferLimit, boolean kycVerified) {
        Objects.requireNonNull(merchantId, "merchantId cannot be null");
        Objects.requireNonNull(legalName, "legalName cannot be null");
        Objects.requireNonNull(dailyTransferLimit, "dailyTransferLimit cannot be null");

        if (merchantId.isBlank()) {
            throw new IllegalArgumentException("merchantId cannot be blank");
        }
        if (legalName.isBlank()) {
            throw new IllegalArgumentException("legalName cannot be blank");
        }
        if (dailyTransferLimit.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("dailyTransferLimit cannot be negative");
        }

        this.merchantId = merchantId;
        this.legalName = legalName;
        this.dailyTransferLimit = dailyTransferLimit.setScale(2, RoundingMode.HALF_UP);
        this.kycVerified = kycVerified;
    }
    public MerchantAccount(String merchantId, String legalName) {
        this(merchantId, legalName, new BigDecimal("500.00"), false);
    }

    public static MerchantAccount createUnverifiedStarter(String merchantId, String legalName) {
        return new MerchantAccount(merchantId, legalName, new BigDecimal("500.00"), false);
    }

    public static MerchantAccount createVerifiedEnterprise(String merchantId, String legalName) {
        return new MerchantAccount(merchantId, legalName, new BigDecimal("100000.00"), true);
    }

    public void completeKycVerification(BigDecimal newDailyLimit) {
        Objects.requireNonNull(newDailyLimit, "newDailyLimit cannot be null");

        if (newDailyLimit.compareTo(new BigDecimal("500.00")) <= 0) {
            throw new IllegalArgumentException("New daily limit must be greater than $500.00");
        }

        this.kycVerified = true;
        this.dailyTransferLimit = newDailyLimit.setScale(2, RoundingMode.HALF_UP);
    }

    public String getMerchantId() { return merchantId; }
    public String getLegalName() { return legalName; }
    public BigDecimal getDailyTransferLimit() { return dailyTransferLimit; }
    public boolean isKycVerified() { return kycVerified; }

    @Override
    public String toString() {
        return merchantId + " (" + legalName + ") | Limit: $" + dailyTransferLimit + " | KYC: " + kycVerified;
    }
}
