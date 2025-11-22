package _26975.q7;

public class Buyer extends Property {
    private String buyerName;
    private String email;

    public Buyer(int id, String agencyName, String location, String phoneNumber,
                 String agentName, String emailAgent, String licenseNumber,
                 String propertyCode, String propertyType, double price,
                 String buyerName, String email) throws RealEstateDataException {
        super(id, agencyName, location, phoneNumber, agentName, emailAgent, licenseNumber,
              propertyCode, propertyType, price);

        if(buyerName == null || buyerName.isEmpty()) throw new RealEstateDataException("Buyer name required");
        if(email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) throw new RealEstateDataException("Invalid email");

        this.buyerName = buyerName;
        this.email = email;
    }

    public String getBuyerName() { return buyerName; }
    public String getEmail() { return email; }
}