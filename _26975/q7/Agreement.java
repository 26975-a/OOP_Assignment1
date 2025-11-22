package _26975.q7;

import java.util.Date;

public class Agreement extends Buyer {
    private Date agreementDate;
    private String terms;

    public Agreement(int id, String agencyName, String location, String phoneNumber,
                     String agentName, String emailAgent, String licenseNumber,
                     String propertyCode, String propertyType, double price,
                     String buyerName, String email,
                     Date agreementDate, String terms) throws RealEstateDataException {
        super(id, agencyName, location, phoneNumber, agentName, emailAgent, licenseNumber,
              propertyCode, propertyType, price, buyerName, email);

        if(agreementDate == null) throw new RealEstateDataException("Agreement date required");
        if(terms == null || terms.isEmpty()) throw new RealEstateDataException("Terms required");

        this.agreementDate = agreementDate;
        this.terms = terms;
    }

    public Date getAgreementDate() { return agreementDate; }
    public String getTerms() { return terms; }
}