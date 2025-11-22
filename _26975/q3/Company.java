package _26975.q3;


public class Company extends Entity {
    private String companyName;
    private String address;
    private String phoneNumber;
    private String email;

    public Company(int id, String createdDate, String updatedDate,
                   String companyName, String address, String phoneNumber, String email)
            throws PayrollDataException {
        super(id, createdDate, updatedDate);

        if (companyName == null || companyName.trim().isEmpty())
            throw new PayrollDataException("Company name required");
        if (address == null || address.trim().isEmpty())
            throw new PayrollDataException("Address required");
        if (phoneNumber == null || !phoneNumber.matches("\\d{10}"))
            throw new PayrollDataException("Phone must be 10 digits");
        if (!isValidEmail(email))
            throw new PayrollDataException("Invalid email");

        this.companyName = companyName.trim();
        this.address = address.trim();
        this.phoneNumber = phoneNumber.trim();
        this.email = email.trim();
    }

    private boolean isValidEmail(String e) {
        return e != null && e.contains("@") && e.indexOf('@') < e.lastIndexOf('.') && e.length() >= 5;
    }

    public String getCompanyName() { return companyName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}
