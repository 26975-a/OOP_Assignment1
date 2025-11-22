package _26975.q6;

import java.util.Date;

public class Withdrawal extends Transaction {
    private double withdrawalAmount;
    private Date withdrawalDate;

    public Withdrawal(int id, String bankName, String branchCode, String address,
                      String accountNumber, String accountType, double balance,
                      String customerName, String email, String phoneNumber,
                      String transactionId, String transactionType, double amount,
                      double withdrawalAmount, Date withdrawalDate) throws BankDataException {
        super(id, bankName, branchCode, address, accountNumber, accountType, balance,
              customerName, email, phoneNumber, transactionId, transactionType, amount);
        if(withdrawalAmount <= 0) throw new BankDataException("Withdrawal amount must be > 0");
        if(withdrawalDate == null) throw new BankDataException("Withdrawal date required");

        this.withdrawalAmount = withdrawalAmount;
        this.withdrawalDate = withdrawalDate;
    }

    public double getWithdrawalAmount() { return withdrawalAmount; }
    public Date getWithdrawalDate() { return withdrawalDate; }
}