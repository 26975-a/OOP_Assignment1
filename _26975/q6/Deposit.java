package _26975.q6;

import java.util.Date;

public class Deposit extends Transaction {
    private double depositAmount;
    private Date depositDate;

    public Deposit(int id, String bankName, String branchCode, String address,
                   String accountNumber, String accountType, double balance,
                   String customerName, String email, String phoneNumber,
                   String transactionId, String transactionType, double amount,
                   double depositAmount, Date depositDate) throws BankDataException {
        super(id, bankName, branchCode, address, accountNumber, accountType, balance,
              customerName, email, phoneNumber, transactionId, transactionType, amount);
        if(depositAmount <= 0) throw new BankDataException("Deposit amount must be > 0");
        if(depositDate == null) throw new BankDataException("Deposit date required");

        this.depositAmount = depositAmount;
        this.depositDate = depositDate;
    }

    public double getDepositAmount() { return depositAmount; }
    public Date getDepositDate() { return depositDate; }
}