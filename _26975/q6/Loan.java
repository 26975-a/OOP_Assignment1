package _26975.q6;

public class Loan extends Transaction {
    private double loanAmount;
    private double interestRate;
    private int duration; // in months

    public Loan(int id, String bankName, String branchCode, String address,
                String accountNumber, String accountType, double balance,
                String customerName, String email, String phoneNumber,
                String transactionId, String transactionType, double amount,
                double loanAmount, double interestRate, int duration) throws BankDataException {
        super(id, bankName, branchCode, address, accountNumber, accountType, balance,
              customerName, email, phoneNumber, transactionId, transactionType, amount);
        if(loanAmount <= 0) throw new BankDataException("Loan amount must be > 0");
        if(interestRate < 0) throw new BankDataException("Interest rate cannot be negative");
        if(duration <= 0) throw new BankDataException("Duration must be > 0");

        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.duration = duration;
    }

    public double getLoanAmount() { return loanAmount; }
    public double getInterestRate() { return interestRate; }
    public int getDuration() { return duration; }
}