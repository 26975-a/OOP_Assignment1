package _26975.q5;

import java.util.Date;

public class Payment extends Charge {
    private String paymentMode;
    private String transactionId;

    public Payment(int id, String companyName, String address, String phoneNumber,
                   String branchName, String locationCode,
                   String vehicleType, String registrationNumber, double dailyRate,
                   String customerName, String licenseNumber, String contactNumber,
                   Date rentalDate, Date returnDate, int rentalDays,
                   double rentalCharge, double penaltyCharge,
                   String paymentMode, String transactionId) {
        super(id, companyName, address, phoneNumber, branchName, locationCode,
              vehicleType, registrationNumber, dailyRate,
              customerName, licenseNumber, contactNumber,
              rentalDate, returnDate, rentalDays,
              rentalCharge, penaltyCharge);

        if(paymentMode == null || paymentMode.isEmpty()) throw new RuntimeException("Payment mode required");
        if(transactionId == null || transactionId.isEmpty()) throw new RuntimeException("Transaction ID required");

        this.paymentMode = paymentMode;
        this.transactionId = transactionId;
    }

    public String getPaymentMode() { return paymentMode; }
    public String getTransactionId() { return transactionId; }
}