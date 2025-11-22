package _26975.q6;

public final class AccountRecord extends Payment {
    public AccountRecord(int id, String bankName, String branchCode, String address,
                         String accountNumber, String accountType, double balance,
                         String customerName, String email, String phoneNumber,
                         String transactionId, String transactionType, double amount,
                         double paymentAmount, java.util.Date paymentDate) throws BankDataException {
        super(id, bankName, branchCode, address, accountNumber, accountType, balance,
              customerName, email, phoneNumber, transactionId, transactionType, amount,
              paymentAmount, paymentDate);
    }

    public double calculateInterest(double loanAmount, double interestRate, int duration) {
        return (loanAmount * interestRate * duration) / 100;
    }
}