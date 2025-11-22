package _26975.q6;

public class Account extends Bank {
    private String accountNumber;
    private String accountType;
    private double balance;

    public Account(int id, String bankName, String branchCode, String address,
                   String accountNumber, String accountType, double balance) throws BankDataException {
        super(id, bankName, branchCode, address);
        if(accountNumber == null || accountNumber.isEmpty()) throw new BankDataException("Account number required");
        if(accountType == null || accountType.isEmpty()) throw new BankDataException("Account type required");
        if(balance < 0) throw new BankDataException("Balance cannot be negative");

        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }
}