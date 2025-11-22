package _26975.q7;

public class Seller extends Property {
    private String sellerName;
    private String contactNumber;

    public Seller(int id, String agencyName, String location, String phoneNumber,
                  String agentName, String email, String licenseNumber,
                  String propertyCode, String propertyType, double price,
                  String sellerName, String contactNumber) throws RealEstateDataException {
        super(id, agencyName, location, phoneNumber, agentName, email, licenseNumber,
              propertyCode, propertyType, price);

        if(sellerName == null || sellerName.isEmpty()) throw new RealEstateDataException("Seller name required");
        if(contactNumber == null || !contactNumber.matches("\\d{10}")) throw new RealEstateDataException("Phone must be 10 digits");

        this.sellerName = sellerName;
        this.contactNumber = contactNumber;
    }

    public String getSellerName() { return sellerName; }
    public String getContactNumber() { return contactNumber; }
}