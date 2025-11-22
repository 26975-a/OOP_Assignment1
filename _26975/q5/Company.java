package _26975.q5;

public class Company extends Entity {
    private String companyName;
    private String address;
    private String phoneNumber;

    public Company(int id, String companyName, String address, String phoneNumber) {
        super(id);
        if(companyName == null || companyName.isEmpty()) throw new RuntimeException("Company name required");
        if(address == null || address.isEmpty()) throw new RuntimeException("Address required");
        if(phoneNumber == null || !phoneNumber.matches("\\d{10}")) throw new RuntimeException("Phone invalid");

        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public String getCompanyName() { return companyName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
}