package _26975.q4;

public class Customer extends Room {
    private String customerName;
    private String customerEmail;
    private String contactNumber;

    public Customer(int id, String hotelName, String address, String phoneNumber, String email,
                    int roomNumber, String roomType, double pricePerNight,
                    String customerName, String customerEmail, String contactNumber) {
        super(id, hotelName, address, phoneNumber, email, roomNumber, roomType, pricePerNight);

        if(customerName == null || customerName.isEmpty()) throw new RuntimeException("Customer name required");
        if(customerEmail == null || !customerEmail.contains("@")) throw new RuntimeException("Email invalid");
        if(contactNumber == null || !contactNumber.matches("\\d{10}")) throw new RuntimeException("Contact invalid");

        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.contactNumber = contactNumber;
    }

    public String getCustomerName() { return customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public String getContactNumber() { return contactNumber; }
}