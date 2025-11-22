package _26975.q5;

public class Customer extends Vehicle {
    private String customerName;
    private String licenseNumber;
    private String contactNumber;

    public Customer(int id, String companyName, String address, String phoneNumber,
                    String branchName, String locationCode,
                    String vehicleType, String registrationNumber, double dailyRate,
                    String customerName, String licenseNumber, String contactNumber) {
        super(id, companyName, address, phoneNumber, branchName, locationCode,
              vehicleType, registrationNumber, dailyRate);
        if(customerName == null || customerName.isEmpty()) throw new RuntimeException("Customer name required");
        if(licenseNumber == null || licenseNumber.isEmpty()) throw new RuntimeException("License required");
        if(contactNumber == null || !contactNumber.matches("\\d{10}")) throw new RuntimeException("Contact invalid");

        this.customerName = customerName;
        this.licenseNumber = licenseNumber;
        this.contactNumber = contactNumber;
    }

    public String getCustomerName() { return customerName; }
    public String getLicenseNumber() { return licenseNumber; }
    public String getContactNumber() { return contactNumber; }
}