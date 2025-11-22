package _26975.q6;

import java.util.Date;

public class Payment extends Transaction {
    private double paymentAmount;
    private Date paymentDate;

    public Payment(int id, String bankName, String branchCode, String address,
                   String accountNumber, String accountType, double balance,
                   String customerName, String email, String phoneNumber,
                   String transactionId, String transactionType, double amount,
                   double paymentAmount, Date paymentDate) throws BankDataException {
        super(id, bankName, branchCode, address, accountNumber, accountType, balance,
              customerName, email, phoneNumber, transactionId, transactionType, amount);
        if(paymentAmount <= 0) throw new BankDataException("Payment amount must be > 0");
        if(paymentDate == null) throw new BankDataException("Payment date required");

        this.paymentAmount = paymentAmount;
        this.paymentDate = paymentDate;
    }

    public double getPaymentAmount() { return paymentAmount; }
    public Date getPaymentDate() { return paymentDate; }
}