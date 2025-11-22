package _26975.q7;

public class Commission extends Payment {
    private double commissionRate;
    private double commissionAmount;

    public Commission(int id, String agencyName, String location, String phoneNumber,
                      String agentName, String emailAgent, String licenseNumber,
                      String propertyCode, String propertyType, double price,
                      String buyerName, String email,
                      java.util.Date agreementDate, String terms,
                      double paymentAmount, java.util.Date paymentDate,
                      double commissionRate) throws RealEstateDataException {
        super(id, agencyName, location, phoneNumber, agentName, emailAgent, licenseNumber,
              propertyCode, propertyType, price, buyerName, email, agreementDate, terms,
              paymentAmount, paymentDate);

        if(commissionRate < 0) throw new RealEstateDataException("Commission rate cannot be negative");

        this.commissionRate = commissionRate;
        this.commissionAmount = (price * commissionRate) / 100;
    }

    public double getCommissionRate() { return commissionRate; }
    public double getCommissionAmount() { return commissionAmount; }
}