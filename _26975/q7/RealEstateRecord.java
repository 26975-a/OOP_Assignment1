package _26975.q7;

public final class RealEstateRecord extends Commission {
    public RealEstateRecord(int id, String agencyName, String location, String phoneNumber,
                            String agentName, String emailAgent, String licenseNumber,
                            String propertyCode, String propertyType, double price,
                            String buyerName, String email,
                            java.util.Date agreementDate, String terms,
                            double paymentAmount, java.util.Date paymentDate,
                            double commissionRate) throws RealEstateDataException {
        super(id, agencyName, location, phoneNumber, agentName, emailAgent, licenseNumber,
              propertyCode, propertyType, price, buyerName, email,
              agreementDate, terms, paymentAmount, paymentDate, commissionRate);
    }
}