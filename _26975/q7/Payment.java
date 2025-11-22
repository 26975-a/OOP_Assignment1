package _26975.q7;

import java.util.Date;

public class Payment extends Agreement {
    private double paymentAmount;
    private Date paymentDate;

    public Payment(int id, String agencyName, String location, String phoneNumber,
                   String agentName, String emailAgent, String licenseNumber,
                   String propertyCode, String propertyType, double price,
                   String buyerName, String email,
                   Date agreementDate, String terms,
                   double paymentAmount, Date paymentDate) throws RealEstateDataException {
        super(id, agencyName, location, phoneNumber, agentName, emailAgent, licenseNumber,
              propertyCode, propertyType, price, buyerName, email, agreementDate, terms);

        if(paymentAmount <= 0) throw new RealEstateDataException("Payment amount must be > 0");
        if(paymentDate == null) throw new RealEstateDataException("Payment date required");

        this.paymentAmount = paymentAmount;
        this.paymentDate = paymentDate;
    }

    public double getPaymentAmount() { return paymentAmount; }
    public Date getPaymentDate() { return paymentDate; }
}