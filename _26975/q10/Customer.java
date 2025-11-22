package _26975.q10;

public class Customer extends Product {
    private String customerName;
    private String contactNumber;
    private String address;

    public Customer(int id, String storeName, String addressStore, String email, String categoryName, String categoryCode,
                    String productName, String productCode, double price,
                    String customerName, String contactNumber, String address) throws ShoppingDataException {
        super(id, storeName, addressStore, email, categoryName, categoryCode, productName, productCode, price);
        if(customerName == null || customerName.isEmpty()) throw new ShoppingDataException("Customer name required");
        if(contactNumber == null || !contactNumber.matches("\\d{10}")) throw new ShoppingDataException("Contact number must be 10 digits");
        if(address == null || address.isEmpty()) throw new ShoppingDataException("Customer address required");
        this.customerName = customerName;
        this.contactNumber = contactNumber;
        this.address = address;
    }

    public String getCustomerName() { return customerName; }
    public String getContactNumber() { return contactNumber; }
    public String getAddress() { return address; }
}