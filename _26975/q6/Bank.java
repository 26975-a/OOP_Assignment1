package _26975.q6;

public class Bank extends Entity {
    private String bankName;
    private String branchCode;
    private String address;

    public Bank(int id, String bankName, String branchCode, String address) throws BankDataException {
        super(id);
        if(bankName == null || bankName.isEmpty()) throw new BankDataException("Bank name required");
        if(branchCode == null || branchCode.length() < 3) throw new BankDataException("Branch code invalid");
        if(address == null || address.isEmpty()) throw new BankDataException("Address required");

        this.bankName = bankName;
        this.branchCode = branchCode;
        this.address = address;
    }

    public String getBankName() { return bankName; }
    public String getBranchCode() { return branchCode; }
    public String getAddress() { return address; }
}