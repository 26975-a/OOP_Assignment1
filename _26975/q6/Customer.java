package _26975.q6;

public class Customer extends Account {
    private String customerName;
    private String email;
    private String phoneNumber;

    public Customer(int id, String bankName, String branchCode, String address,
                    String accountNumber, String accountType, double balance,
                    String customerName, String email, String phoneNumber) throws BankDataException {
        super(id, bankName, branchCode, address, accountNumber, accountType, balance);
        if(customerName == null || customerName.isEmpty()) throw new BankDataException("Customer name required");
        if(email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) throw new BankDataException("Invalid email");
        if(phoneNumber == null || !phoneNumber.matches("\\d{10}")) throw new BankDataException("Phone must be 10 digits");

        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getCustomerName() { return customerName; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
}